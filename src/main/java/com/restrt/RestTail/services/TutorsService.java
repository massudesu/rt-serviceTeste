package com.restrt.RestTail.services;

import com.restrt.RestTail.dto.TutorResponse;
import com.restrt.RestTail.dto.TutorsOverview;
import com.restrt.RestTail.entities.*;
import com.restrt.RestTail.enums.BillingsStatus;
import com.restrt.RestTail.enums.SchedulingsStatus;
import com.restrt.RestTail.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TutorsService {

    private final ClientsRepository clients;
    private final PetsRepository pets;
    private final AddressesRepository addresses;
    private final SubscriptionsRepository subscriptions;
    private final SchedulingsRepository schedulings;
    private final BillingsRepository billings;

    public TutorsService(ClientsRepository clients, PetsRepository pets, AddressesRepository addresses,
                         SubscriptionsRepository subscriptions, SchedulingsRepository schedulings,
                         BillingsRepository billings) {
        this.clients = clients;
        this.pets = pets;
        this.addresses = addresses;
        this.subscriptions = subscriptions;
        this.schedulings = schedulings;
        this.billings = billings;
    }

    @Transactional(readOnly = true)
    public TutorsOverview list(String query, String filter) {
        Map<Long, List<Pets>> petsByClient = pets.findAll().stream()
                .collect(Collectors.groupingBy(p -> p.getClient().getId()));

        Map<Long, Addresses> addressByClient = new HashMap<>();
        addresses.findAll().forEach(a -> addressByClient.putIfAbsent(a.getClient().getId(), a));

        Map<Long, Subscriptions> planByClient = new HashMap<>();
        subscriptions.findByActive(true).forEach(s -> planByClient.putIfAbsent(s.getClient().getId(), s));

        LocalDateTime now = LocalDateTime.now();
        Map<Long, Schedulings> lastVisitByClient = new HashMap<>();
        for (Schedulings s : schedulings.findAll()) {
            boolean counts = s.getDateTime() != null
                    && !s.getDateTime().isAfter(now)
                    && s.getStatus() != SchedulingsStatus.CANCELADO;
            if (counts) {
                lastVisitByClient.merge(s.getClient().getId(), s,
                        (a, b) -> a.getDateTime().isAfter(b.getDateTime()) ? a : b);
            }
        }

        Set<Long> overdueClients = billings.findByStatus(BillingsStatus.VENCIDO).stream()
                .map(b -> b.getClient().getId())
                .collect(Collectors.toSet());

        String text = query == null ? "" : query.trim().toLowerCase();
        String digits = text.replaceAll("\\D", "");
        String mode = filter == null ? "ALL" : filter.toUpperCase();

        long total = 0;
        long withPets = 0;
        long overdue = 0;
        List<TutorResponse> result = new ArrayList<>();

        for (Clients client : clients.findAll()) {
            Users user = client.getUser();
            List<Pets> clientPets = petsByClient.getOrDefault(client.getId(), List.of());
            boolean isOverdue = overdueClients.contains(client.getId());

            total++;
            if (!clientPets.isEmpty()) withPets++;
            if (isOverdue) overdue++;

            boolean matchesFilter = switch (mode) {
                case "PETS" -> !clientPets.isEmpty();
                case "OVERDUE" -> isOverdue;
                default -> true;
            };
            if (!matchesFilter || !matchesQuery(user, text, digits)) {
                continue;
            }

            Addresses address = addressByClient.get(client.getId());
            Subscriptions subscription = planByClient.get(client.getId());
            Schedulings last = lastVisitByClient.get(client.getId());

            result.add(new TutorResponse(
                    client.getId(),
                    user.getName(),
                    maskCpf(user.getCpf()),
                    user.getPhone(),
                    address == null ? null : address.getDistrict(),
                    address == null ? null : address.getCity(),
                    address == null ? null : address.getState(),
                    clientPets.stream().map(p -> new TutorResponse.PetInfo(p.getName(), p.getBreed())).toList(),
                    subscription == null ? null : subscription.getPlan().getName(),
                    last == null ? null : new TutorResponse.LastVisit(
                            last.getDateTime(),
                            last.getService().getName(),
                            last.getEmployee().getUser().getName()),
                    Boolean.TRUE.equals(user.getActive()),
                    isOverdue));
        }

        result.sort(Comparator.comparing(TutorResponse::name, String.CASE_INSENSITIVE_ORDER));
        return new TutorsOverview(total, withPets, overdue, result);
    }

    private boolean matchesQuery(Users user, String text, String digits) {
        if (text.isEmpty()) {
            return true;
        }
        if (user.getName().toLowerCase().contains(text)) {
            return true;
        }
        if (digits.isEmpty()) {
            return false;
        }
        String cpf = user.getCpf() == null ? "" : user.getCpf().replaceAll("\\D", "");
        String phone = user.getPhone() == null ? "" : user.getPhone().replaceAll("\\D", "");
        return cpf.contains(digits) || phone.contains(digits);
    }

    public static String maskCpf(String cpf) {
        if (cpf == null || cpf.length() != 14) {
            return null;
        }
        return cpf.substring(0, 4) + "***" + cpf.substring(7);
    }
}
