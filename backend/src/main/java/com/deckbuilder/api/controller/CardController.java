package com.deckbuilder.api.controller;

import com.deckbuilder.api.dto.CardResponse;
import com.deckbuilder.api.dto.CardSearchResponse;
import com.deckbuilder.api.entity.Card;
import com.deckbuilder.api.repository.CardRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardRepository cards;

    public CardController(CardRepository cards) {
        this.cards = cards;
    }

    @GetMapping
    public CardSearchResponse search(@RequestParam(defaultValue = "") String query,
                                     @RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "20") int size) {
        Page<Card> result = cards.findByNameContainingIgnoreCaseOrTypeLineContainingIgnoreCase(
                query, query, PageRequest.of(Math.max(page - 1, 0), size, Sort.by("name")));
        List<CardResponse> hits = result.getContent().stream().map(CardResponse::from).toList();
        return new CardSearchResponse(hits, page, result.getTotalElements());
    }
}
