package com.restrt.RestTail.dto;

import java.util.List;

public record PetsOverview(long total, long dogs, long cats, long exotics, List<PetRow> pets) {
}
