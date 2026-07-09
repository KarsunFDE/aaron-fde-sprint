package com.deckbuilder.api.controller;

import com.deckbuilder.api.dto.AddCardRequest;
import com.deckbuilder.api.dto.CreateDeckRequest;
import com.deckbuilder.api.dto.DeckCardResponse;
import com.deckbuilder.api.dto.DeckDetailResponse;
import com.deckbuilder.api.dto.DeckSummaryResponse;
import com.deckbuilder.api.service.DeckService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/decks")
public class DeckController {

    private final DeckService deckService;

    public DeckController(DeckService deckService) {
        this.deckService = deckService;
    }

    @GetMapping
    public List<DeckSummaryResponse> list() {
        return deckService.list();
    }

    @GetMapping("/{id}")
    public DeckDetailResponse get(@PathVariable Long id) {
        return deckService.detail(id).orElse(null);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DeckDetailResponse create(@Valid @RequestBody CreateDeckRequest request) {
        return deckService.create(request);
    }

    @PostMapping("/{id}/cards")
    @ResponseStatus(HttpStatus.CREATED)
    public DeckCardResponse addCard(@PathVariable Long id, @Valid @RequestBody AddCardRequest request) {
        return deckService.addCard(id, request.cardId());
    }
}
