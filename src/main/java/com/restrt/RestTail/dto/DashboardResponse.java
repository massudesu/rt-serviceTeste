package com.restrt.RestTail.dto;

import com.restrt.RestTail.enums.ServicesType;

import java.time.LocalDateTime;
import java.util.List;

public record DashboardResponse(
        long consultationsToday,
        long consultationsDone,
        long vaccinesToday,
        long groomingToday,
        long groomingDone,
        long activePlans,
        long appointmentsToday,
        List<Appointment> appointments) {

    public record Appointment(
            LocalDateTime dateTime,
            String petName,
            String petBreed,
            String tutorName,
            String service,
            ServicesType serviceType,
            String employeeName) {
    }
}
