package com.restrt.RestTail.config;

import com.restrt.RestTail.entities.*;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
@Order(2)
@ConditionalOnProperty(name = "app.seed-demo", havingValue = "true")
public class DemoDataSeeder implements CommandLineRunner {

    private final UsersRepository users;
    private final ClientsRepository clients;
    private final EmployeesRepository employees;
    private final AddressesRepository addresses;
    private final PetsRepository pets;
    private final PlansRepository plans;
    private final SubscriptionsRepository subscriptions;
    private final ServicesRepository services;
    private final VeterinaryClinicsRepository clinics;
    private final SchedulingsRepository schedulings;
    private final BillingsRepository billings;
    private final ChartsRepository charts;
    private final VaccinesRepository vaccines;
    private final PasswordEncoder passwordEncoder;

    public DemoDataSeeder(UsersRepository users, ClientsRepository clients, EmployeesRepository employees,
                          AddressesRepository addresses, PetsRepository pets, PlansRepository plans,
                          SubscriptionsRepository subscriptions, ServicesRepository services,
                          VeterinaryClinicsRepository clinics, SchedulingsRepository schedulings,
                          BillingsRepository billings, ChartsRepository charts, VaccinesRepository vaccines,
                          PasswordEncoder passwordEncoder) {
        this.users = users;
        this.clients = clients;
        this.employees = employees;
        this.addresses = addresses;
        this.pets = pets;
        this.plans = plans;
        this.subscriptions = subscriptions;
        this.services = services;
        this.clinics = clinics;
        this.schedulings = schedulings;
        this.billings = billings;
        this.charts = charts;
        this.vaccines = vaccines;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (plans.count() > 0) {
            return;
        }

        Plans essencial = plan("Plano Essencial", "Consultas e vacinas básicas", "49.90");
        Plans bemEstar = plan("Plano Bem-Estar", "Essencial + exames e banho mensal", "89.90");
        Plans completo = plan("Plano Completo", "Bem-Estar + cirurgias e urgência 24h", "149.90");

        Services consulta = service("Consulta de Rotina", ServicesType.CONSULTA, "150.00", 30);
        Services vacina = service("Vacina V8 + Raiva", ServicesType.OUTROS, "120.00", 20);
        Services banho = service("Banho e Tosa Geral", ServicesType.BANHO_TOSA, "80.00", 60);
        Services retorno = service("Retorno de Exame", ServicesType.CONSULTA, "90.00", 30);

        VeterinaryClinics clinic = clinics.save(VeterinaryClinics.builder()
                .name("RestTail Matriz")
                .phone("(11) 3000-0000")
                .address("Av. Paulista, 1000 - São Paulo/SP")
                .email("contato@resttail.com")
                .build());

        Employees camila = employee("Dra. Camila Rocha", "camila@resttail.com", "111.111.111-11", "(11) 97000-0001", EmployeesType.VETERINARIO, "6500.00");
        Employees lucas = employee("Dr. Lucas Prado", "lucas@resttail.com", "222.222.222-22", "(11) 97000-0002", EmployeesType.VETERINARIO, "6500.00");
        Employees amanda = employee("Amanda Reis", "amanda@resttail.com", "333.333.333-33", "(11) 97000-0003", EmployeesType.PETSHOP, "3200.00");

        Clients juliana = client("Juliana Martins", "juliana@email.com", "341.456.908-12", "(11) 99989-1111", LocalDate.of(1990, 5, 14));
        Clients carlos = client("Carlos Silva", "carlos@email.com", "192.331.431-88", "(11) 98888-2222", LocalDate.of(1985, 9, 2));
        Clients fernanda = client("Fernanda Souza", "fernanda@email.com", "874.521.112-04", "(11) 97777-3333", LocalDate.of(1993, 1, 27));
        Clients ricardo = client("Ricardo Alves", "ricardo@email.com", "440.872.210-91", "(11) 96666-4444", LocalDate.of(1979, 11, 30));
        Clients camilaD = client("Camila Duarte", "camila.duarte@email.com", "501.664.782-33", "(11) 95555-5555", LocalDate.of(1996, 7, 8));

        address(juliana, "Rua das Flores", "120", "Jardim América", "01450-000");
        address(carlos, "Rua Cardeal Arcoverde", "45", "Pinheiros", "05407-000");
        address(fernanda, "Rua Domingos de Morais", "300", "Vila Mariana", "04010-000");
        address(ricardo, "Av. Ibirapuera", "2000", "Moema", "04029-000");
        address(camilaD, "Rua Treze de Maio", "88", "Bela Vista", "01327-000");

        Pets thor = pet("Thor", "Cachorro", "Golden Retriever", "Macho", 3, "30.50", "BR-982.000.124", juliana);
        Pets nina = pet("Nina", "Cachorro", "Poodle Toy", "Fêmea", 5, "4.20", "BR-982.000.772", carlos);
        Pets batata = pet("Batata", "Coelho", "Mini Lop", "Macho", 2, "1.80", "BR-982.000.901", fernanda);
        Pets mel = pet("Mel", "Gato", "Siamês", "Fêmea", 4, "3.90", "BR-982.000.419", ricardo);
        Pets pipoco = pet("Pipoco", "Cachorro", "SRD", "Macho", 6, "12.00", "BR-982.000.853", camilaD);

        subscribe(juliana, completo);
        Subscriptions carlosPlan = subscribe(carlos, essencial);
        subscribe(fernanda, bemEstar);
        subscribe(ricardo, completo);
        subscribe(camilaD, essencial);

        billings.save(Billings.builder()
                .number("FAT-0001")
                .type(BillingsType.ASSINATURA)
                .dueDate(LocalDate.now().minusDays(10))
                .subtotal(new BigDecimal("49.90"))
                .status(BillingsStatus.VENCIDO)
                .client(carlos)
                .subscription(carlosPlan)
                .build());

        LocalDate today = LocalDate.now();
        schedule(today, 9, 0, juliana, thor, consulta, camila, clinic, SchedulingsStatus.CONCLUIDO);
        schedule(today, 9, 30, ricardo, mel, vacina, lucas, clinic, SchedulingsStatus.CONFIRMADO);
        schedule(today, 10, 0, camilaD, pipoco, banho, amanda, clinic, SchedulingsStatus.AGENDADO);
        schedule(today, 10, 30, carlos, nina, retorno, camila, clinic, SchedulingsStatus.AGENDADO);
        schedule(today.minusDays(10), 14, 0, fernanda, batata, consulta, lucas, clinic, SchedulingsStatus.CONCLUIDO);
        schedule(today.plusDays(1), 11, 0, juliana, thor, banho, amanda, clinic, SchedulingsStatus.AGENDADO);

        Charts melChart = charts.save(Charts.builder().pet(mel).medicHistory("Sem intercorrências.").build());
        vaccines.save(Vaccines.builder()
                .vaccineName("V8")
                .applicationDate(today)
                .nextDose(today.plusYears(1))
                .chart(melChart)
                .build());
    }

    private Plans plan(String name, String description, String price) {
        return plans.save(Plans.builder().name(name).description(description).price(new BigDecimal(price)).duration(12).build());
    }

    private Services service(String name, ServicesType type, String price, int duration) {
        return services.save(Services.builder().name(name).type(type).price(new BigDecimal(price)).duration(duration).build());
    }

    private Employees employee(String name, String email, String cpf, String phone, EmployeesType type, String salary) {
        Users user = users.save(Users.builder()
                .name(name).email(email).cpf(cpf).phone(phone)
                .password(passwordEncoder.encode("func12345"))
                .type(UsersType.FUNCIONARIO)
                .build());
        return employees.save(Employees.builder()
                .employeeType(type)
                .admissionDate(LocalDate.now().minusYears(1))
                .salary(new BigDecimal(salary))
                .user(user)
                .build());
    }

    private Clients client(String name, String email, String cpf, String phone, LocalDate birthday) {
        Users user = users.save(Users.builder()
                .name(name).email(email).cpf(cpf).phone(phone)
                .password(passwordEncoder.encode("cliente123"))
                .type(UsersType.CLIENTE)
                .build());
        return clients.save(Clients.builder().birthday(birthday).user(user).build());
    }

    private void address(Clients client, String street, String number, String district, String cep) {
        addresses.save(Addresses.builder()
                .street(street).number(number).district(district)
                .city("São Paulo").state("SP").cep(cep)
                .client(client)
                .build());
    }

    private Pets pet(String name, String species, String breed, String gender, int years, String weight, String microchip, Clients client) {
        return pets.save(Pets.builder()
                .name(name).species(species).breed(breed).gender(gender)
                .birthdate(LocalDate.now().minusYears(years))
                .weight(new BigDecimal(weight))
                .microchip(microchip)
                .client(client)
                .build());
    }

    private Subscriptions subscribe(Clients client, Plans plan) {
        return subscriptions.save(Subscriptions.builder()
                .startDate(LocalDate.now().minusMonths(2))
                .finishDate(LocalDate.now().plusMonths(10))
                .client(client)
                .plan(plan)
                .build());
    }

    private void schedule(LocalDate day, int hour, int minute, Clients client, Pets pet, Services service,
                          Employees employee, VeterinaryClinics clinic, SchedulingsStatus status) {
        schedulings.save(Schedulings.builder()
                .dateTime(LocalDateTime.of(day, LocalTime.of(hour, minute)))
                .status(status)
                .client(client).pet(pet).service(service).employee(employee).clinic(clinic)
                .build());
    }
}
