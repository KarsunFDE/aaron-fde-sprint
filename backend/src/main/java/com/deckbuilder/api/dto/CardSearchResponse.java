package com.deckbuilder.api.dto;

import java.util.List;

public record CardSearchResponse(List<CardResponse> cards, int page, long totalMatches) {
}
