package com.deckbuilder.api.dto;

import java.util.List;

public record DeckDetailResponse(
        Long id,
        String title,
        String description,
        OwnerResponse owner,
        List<DeckCardResponse> cards) {
}
