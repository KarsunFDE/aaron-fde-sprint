package com.deckbuilder.api.dto;

public record DeckCardResponse(CardResponse card, int quantity, boolean commander) {
}
