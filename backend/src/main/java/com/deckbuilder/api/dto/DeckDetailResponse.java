package com.deckbuilder.api.dto;

import com.deckbuilder.api.entity.User;

import java.util.List;

public record DeckDetailResponse(
        Long id,
        String title,
        String description,
        User owner,
        List<DeckCardResponse> cards) {
}
