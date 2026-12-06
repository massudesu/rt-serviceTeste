package com.restrt.RestTail.services;

import com.restrt.RestTail.dto.PetRequest;
import com.restrt.RestTail.dto.PetResponse;
import com.restrt.RestTail.dto.PetRow;
import com.restrt.RestTail.dto.PetsOverview;
import com.restrt.RestTail.entities.*;
import com.restrt.RestTail.enums.SchedulingsStatus;
import com.restrt.RestTail.repositories.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class PetsService {

    private final PetsRepository pets;
    private final ClientsRepository clients;
    private final SubscriptionsRepository subscriptions;
    private final SchedulingsRepository schedulings;
    private final VaccinesRepository vaccines;

    public PetsService(PetsRepository pets, ClientsRepository clients, SubscriptionsRepository subscriptions,
                       SchedulingsRepository schedulings, VaccinesRepository vaccines) {
        this.pets = pets;
        this.clients = clients;
        this.subscriptions = subscriptions;
        this.schedulings = schedulings;
        this.vaccines = vaccines;
    }

    @Transactional(readOnly = true)
    public PetsOverview directory(String query, String filter) {
        List<PetRow> all = rows(pets.findAll());

        long dogs = all.stream().filter(p -> "DOG".equals(p.category())).count();
        long cats = all.stream().filter(p -> "CAT".equals(p.category())).count();
        long exotics = all.size() - dogs - cats;

        String text = query == null ? "" : query.trim().toLowerCase();
        String mode = filter == null ? "ALL" : filter.toUpperCase();

        List<PetRow> result = all.stream()
                .filter(p -> mode.equals("ALL") || mode.equals(p.category()))
                .filter(p -> text.isEmpty()
                        || p.name().toLowerCase().contains(text)
                        || p.tutorName().toLowerCase().contains(text)
                        || (p.microchip() != null && p.microchip().toLowerCase().contains(text)))
                .sorted(Comparator.comparing(PetRow::name, String.CASE_INSENSITIVE_ORDER))
                .toList();

        return new PetsOverview(all.size(), dogs, cats, exotics, result);
    }

    @Transactional(readOnly = true)
    public PetRow detail(Long id) {
        Pets pet = pets.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet não encontrado."));
        return rows(List.of(pet)).get(0);
    }

    @Transactional(readOnly = true)
    public List<PetResponse> listByClient(Long clientId) {
        return pets.findByClientId(clientId).stream().map(PetResponse::from).toList();
    }

    @Transactional
    public PetResponse registerForTutor(PetRequest request) {
        if (request.clientId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Escolha o tutor do pet.");
        }
        Clients client = clients.findById(request.clientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutor não encontrado."));
        return create(client, request);
    }

    @Transactional
    public PetResponse create(Clients client, PetRequest request) {
        Pets pet = pets.save(Pets.builder()
                .name(request.name().trim())
                .species(request.species().trim())
                .breed(blankToNull(request.breed()))
                .gender(blankToNull(request.gender()))
                .birthdate(request.birthdate())
                .weight(request.weight())
                .microchip(blankToNull(request.microchip()))
                .observations(blankToNull(request.observations()))
                .client(client)
                .build());
        return PetResponse.from(pet);
    }

    private List<PetRow> rows(List<Pets> list) {
        Map<Long, Subscriptions> planByClient = new HashMap<>();
        subscriptions.findByActive(true).forEach(s -> planByClient.putIfAbsent(s.getClient().getId(), s));

        LocalDateTime now = LocalDateTime.now();
        Comparator<Schedulings> byDate = Comparator.comparing(Schedulings::getDateTime);
        Map<Long, Schedulings> lastByPet = new HashMap<>();
        Set<Long> withFutureVisit = new HashSet<>();
        for (Schedulings s : schedulings.findAll()) {
            if (s.getDateTime() == null || s.getStatus() == SchedulingsStatus.CANCELADO) {
                continue;
            }
            Long petId = s.getPet().getId();
            if (s.getDateTime().isAfter(now)) {
                withFutureVisit.add(petId);
            } else {
                lastByPet.merge(petId, s, (a, b) -> byDate.compare(a, b) >= 0 ? a : b);
            }
        }

        LocalDate today = LocalDate.now();
        Map<Long, String> pendingByPet = new HashMap<>();
        for (Vaccines v : vaccines.findAll()) {
            if (v.getNextDose() != null && v.getNextDose().isBefore(today)) {
                pendingByPet.putIfAbsent(v.getChart().getPet().getId(), v.getVaccineName());
            }
        }

        List<PetRow> rows = new ArrayList<>();
        for (Pets pet : list) {
            Clients client = pet.getClient();
            Users tutor = client.getUser();
            Subscriptions subscription = planByClient.get(client.getId());
            Schedulings last = lastByPet.get(pet.getId());
            String pending = pendingByPet.get(pet.getId());

            String status = pending != null ? "VACINA_PENDENTE"
                    : withFutureVisit.contains(pet.getId()) ? "RETORNO_MARCADO" : "EM_DIA";

            rows.add(new PetRow(
                    pet.getId(),
                    pet.getName(),
                    pet.getGender(),
                    pet.getBirthdate(),
                    pet.getWeight(),
                    pet.getSpecies(),
                    category(pet.getSpecies()),
                    pet.getBreed(),
                    pet.getPhoto(),
                    pet.getMicrochip(),
                    pet.getObservations(),
                    client.getId(),
                    tutor.getName(),
                    tutor.getPhone(),
                    TutorsService.maskCpf(tutor.getCpf()),
                    subscription == null ? null : subscription.getPlan().getName(),
                    last == null ? null : new PetRow.LastVisit(last.getDateTime(), last.getEmployee().getUser().getName()),
                    status,
                    pending));
        }
        return rows;
    }

    private static String category(String species) {
        String s = species == null ? "" : species.trim().toLowerCase();
        if (s.startsWith("cachorr") || s.startsWith("cadel") || s.equals("cão") || s.equals("cao")) {
            return "DOG";
        }
        if (s.startsWith("gat")) {
            return "CAT";
        }
        return "EXOTIC";
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
