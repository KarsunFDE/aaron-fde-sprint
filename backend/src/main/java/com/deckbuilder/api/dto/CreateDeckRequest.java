package com.deckbuilder.api.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateDeckRequest(@NotBlank String title, String description) {
}
