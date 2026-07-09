package com.deckbuilder.api.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AddCardRequest(@NotNull UUID cardId) {
}
