package com.restrt.RestTail.services;

import com.restrt.RestTail.dto.DashboardResponse;
import com.restrt.RestTail.entities.Schedulings;
import com.restrt.RestTail.enums.SchedulingsStatus;
import com.restrt.RestTail.enums.ServicesType;
import com.restrt.RestTail.repositories.SchedulingsRepository;
import com.restrt.RestTail.repositories.SubscriptionsRepository;
import com.restrt.RestTail.repositories.VaccinesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardService {

    private static final int MAX_APPOINTMENTS = 4;

    private final SchedulingsRepository schedulings;
    private final VaccinesRepository vaccines;
    private final SubscriptionsRepository subscriptions;

    public DashboardService(SchedulingsRepository schedulings, VaccinesRepository vaccines,
                            SubscriptionsRepository subscriptions) {
        this.schedulings = schedulings;
        this.vaccines = vaccines;
        this.subscriptions = subscriptions;
    }

    @Transactional(readOnly = true)
    public DashboardResponse summary() {
        LocalDate today = LocalDate.now();
        List<Schedulings> todays = schedulings
                .findByDateTimeBetweenOrderByDateTimeAsc(today.atStartOfDay(), today.plusDays(1).atStartOfDay())
                .stream()
                .filter(s -> s.getStatus() != SchedulingsStatus.CANCELADO)
                .toList();

        List<DashboardResponse.Appointment> appointments = todays.stream()
                .limit(MAX_APPOINTMENTS)
                .map(s -> new DashboardResponse.Appointment(
                        s.getDateTime(),
                        s.getPet().getName(),
                        s.getPet().getBreed() != null ? s.getPet().getBreed() : s.getPet().getSpecies(),
                        s.getClient().getUser().getName(),
                        s.getService().getName(),
                        s.getService().getType(),
                        s.getEmployee().getUser().getName()))
                .toList();

        return new DashboardResponse(
                count(todays, ServicesType.CONSULTA, false),
                count(todays, ServicesType.CONSULTA, true),
                vaccines.countByApplicationDate(today),
                count(todays, ServicesType.BANHO_TOSA, false),
                count(todays, ServicesType.BANHO_TOSA, true),
                subscriptions.countByActive(true),
                todays.size(),
                appointments);
    }

    private long count(List<Schedulings> list, ServicesType type, boolean onlyDone) {
        return list.stream()
                .filter(s -> s.getService().getType() == type)
                .filter(s -> !onlyDone || s.getStatus() == SchedulingsStatus.CONCLUIDO)
                .count();
    }
}
