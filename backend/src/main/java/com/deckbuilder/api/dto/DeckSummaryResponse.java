package com.deckbuilder.api.dto;

public record DeckSummaryResponse(Long id, String title, String description, Long cardCount) {
}
