package com.restrt.RestTail.services;

import com.restrt.RestTail.dto.*;
import com.restrt.RestTail.entities.Addresses;
import com.restrt.RestTail.entities.Clients;
import com.restrt.RestTail.entities.Employees;
import com.restrt.RestTail.entities.Users;
import com.restrt.RestTail.enums.UsersType;
import com.restrt.RestTail.repositories.AddressesRepository;
import com.restrt.RestTail.repositories.ClientsRepository;
import com.restrt.RestTail.repositories.EmployeesRepository;
import com.restrt.RestTail.repositories.UsersRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class AccountsService {

    private final UsersRepository users;
    private final ClientsRepository clients;
    private final EmployeesRepository employees;
    private final AddressesRepository addresses;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokens;

    public AccountsService(UsersRepository users, ClientsRepository clients, EmployeesRepository employees,
                           AddressesRepository addresses, PasswordEncoder passwordEncoder, TokenService tokens) {
        this.users = users;
        this.clients = clients;
        this.employees = employees;
        this.addresses = addresses;
        this.passwordEncoder = passwordEncoder;
        this.tokens = tokens;
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        Users user = users.findByEmail(normalize(request.email()))
                .filter(u -> passwordEncoder.matches(request.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos."));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Conta desativada. Fale com a administração.");
        }
        return new AuthResponse(tokens.generate(user), profile(user));
    }

    @Transactional
    public AuthResponse registerClient(RegisterRequest request) {
        Users user = createUser(request.name(), request.email(), request.phone(), request.cpf(),
                request.password(), UsersType.CLIENTE);
        clients.save(Clients.builder().birthday(request.birthday()).user(user).build());
        return new AuthResponse(tokens.generate(user), profile(user));
    }

    @Transactional(readOnly = true)
    public UserResponse me(Long userId) {
        return profile(findActiveUser(userId));
    }

    @Transactional
    public UserResponse updateProfile(Long userId, ProfileUpdateRequest request) {
        Users user = findActiveUser(userId);
        user.setName(request.name().trim());
        user.setPhone(request.phone().trim());
        return profile(users.save(user));
    }

    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Users user = createUser(request.name(), request.email(), request.phone(), request.cpf(),
                request.password(), UsersType.FUNCIONARIO);

        Employees employee = employees.save(Employees.builder()
                .employeeType(request.employeeType())
                .admissionDate(request.admissionDate() != null ? request.admissionDate() : LocalDate.now())
                .salary(request.salary())
                .observations(request.observations())
                .user(user)
                .build());
        return EmployeeResponse.from(employee);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> listEmployees() {
        return employees.findAll().stream()
                .map(EmployeeResponse::from)
                .sorted(Comparator.comparing(EmployeeResponse::name, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Transactional
    public EmployeeResponse setEmployeeActive(Long employeeId, boolean active) {
        Employees employee = employees.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionário não encontrado."));
        employee.setActive(active);
        employee.getUser().setActive(active);
        return EmployeeResponse.from(employees.save(employee));
    }

    @Transactional
    public TutorCreated createTutor(TutorRequest request) {
        String temporaryPassword = generatePassword();
        Users user = createUser(request.name(), request.email(), request.phone(), request.cpf(),
                temporaryPassword, UsersType.CLIENTE);
        Clients client = clients.save(Clients.builder().birthday(request.birthday()).user(user).build());
        saveAddress(client, request.address());
        return new TutorCreated(client.getId(), user.getName(), temporaryPassword);
    }

    @Transactional(readOnly = true)
    public TutorDetail tutorDetail(Long clientId) {
        Clients client = clients.findById(clientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutor não encontrado."));
        Users user = client.getUser();
        return new TutorDetail(client.getId(), user.getName(), user.getEmail(), user.getPhone(),
                TutorsService.maskCpf(user.getCpf()), client.getBirthday(), addressOf(client));
    }

    @Transactional
    public TutorDetail updateTutor(Long clientId, TutorUpdateRequest request) {
        Clients client = clients.findById(clientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutor não encontrado."));
        Users user = client.getUser();
        user.setName(request.name().trim());
        user.setPhone(request.phone().trim());
        client.setBirthday(request.birthday());
        clients.save(client);
        saveAddress(client, request.address());
        return tutorDetail(clientId);
    }

    @Transactional(readOnly = true)
    public Clients clientOf(Long userId) {
        return clients.findByUserId(userId).stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "Disponível apenas para clientes."));
    }

    @Transactional(readOnly = true)
    public AddressData myAddress(Long userId) {
        return addressOf(clientOf(userId));
    }

    @Transactional
    public AddressData saveMyAddress(Long userId, AddressData data) {
        if (isEmpty(data) || isBlank(data.street()) || isBlank(data.city()) || isBlank(data.state()) || isBlank(data.cep())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha CEP, rua, cidade e UF.");
        }
        Clients client = clientOf(userId);
        saveAddress(client, data);
        return addressOf(client);
    }

    private AddressData addressOf(Clients client) {
        return addresses.findByClientId(client.getId()).stream().findFirst()
                .map(a -> new AddressData(a.getStreet(), a.getNumber(), a.getDistrict(), a.getCity(), a.getState(), a.getCep()))
                .orElse(null);
    }

    private void saveAddress(Clients client, AddressData data) {
        if (isEmpty(data)) {
            return;
        }
        Addresses address = addresses.findByClientId(client.getId()).stream().findFirst()
                .orElseGet(() -> Addresses.builder().client(client).build());
        address.setStreet(data.street());
        address.setNumber(data.number());
        address.setDistrict(data.district());
        address.setCity(data.city());
        address.setState(data.state() == null ? null : data.state().toUpperCase());
        address.setCep(data.cep());
        addresses.save(address);
    }

    private boolean isEmpty(AddressData d) {
        return d == null || (isBlank(d.street()) && isBlank(d.number()) && isBlank(d.district())
                && isBlank(d.city()) && isBlank(d.state()) && isBlank(d.cep()));
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private String generatePassword() {
        String alphabet = "abcdefghijkmnpqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            password.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return password.toString();
    }

    private Users createUser(String name, String email, String phone, String cpf, String password, UsersType type) {
        String normalizedEmail = normalize(email);
        if (users.existsByEmail(normalizedEmail)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este e-mail já está cadastrado.");
        }
        if (users.existsByCpf(cpf)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este CPF já está cadastrado.");
        }
        return users.save(Users.builder()
                .name(name.trim())
                .email(normalizedEmail)
                .phone(phone.trim())
                .cpf(cpf)
                .password(passwordEncoder.encode(password))
                .type(type)
                .build());
    }

    private Users findActiveUser(Long userId) {
        Users user = users.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));
        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Conta desativada.");
        }
        return user;
    }

    private UserResponse profile(Users user) {
        Clients client = clients.findByUserId(user.getId()).stream().findFirst().orElse(null);
        Employees employee = employees.findByUserId(user.getId()).stream().findFirst().orElse(null);

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getCpf(),
                user.getType(),
                employee == null ? null : employee.getEmployeeType(),
                client == null ? null : client.getBirthday(),
                employee == null ? null : employee.getAdmissionDate(),
                user.getRegisterDate());
    }

    private String normalize(String email) {
        return email.trim().toLowerCase();
    }
}
