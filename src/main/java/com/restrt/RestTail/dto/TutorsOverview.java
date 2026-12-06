package com.restrt.RestTail.dto;

import java.util.List;

public record TutorsOverview(long total, long withPets, long overdue, List<TutorResponse> tutors) {
}
