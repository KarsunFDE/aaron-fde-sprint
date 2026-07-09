package com.deckbuilder.api.dto;

import com.deckbuilder.api.entity.Card;

import java.util.UUID;

public record CardResponse(
        UUID id,
        String name,
        String manaCost,
        Double cmc,
        String typeLine,
        String oracleText,
        String colorIdentity,
        String legalityCommander,
        String imageUri) {

    public static CardResponse from(Card card) {
        return new CardResponse(
                card.getId(),
                card.getName(),
                card.getManaCost(),
                card.getCmc(),
                card.getTypeLine(),
                card.getOracleText(),
                card.getColorIdentity(),
                card.getLegalityCommander(),
                card.getImageUri());
    }
}
