package com.deckbuilder.api.controller;

import com.deckbuilder.api.dto.AddCardRequest;
import com.deckbuilder.api.dto.CreateDeckRequest;
import com.deckbuilder.api.dto.DeckCardResponse;
import com.deckbuilder.api.dto.DeckDetailResponse;
import com.deckbuilder.api.dto.DeckSummaryResponse;
import com.deckbuilder.api.service.DeckService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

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
        return deckService.detail(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Deck not found"));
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

    @DeleteMapping("/{id}/cards/{cardId}")
    public ResponseEntity<DeckCardResponse> removeCard(@PathVariable Long id, @PathVariable UUID cardId) {
        return deckService.removeCard(id, cardId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PutMapping("/{id}/cards/{cardId}/commander")
    public DeckCardResponse setCommander(@PathVariable Long id, @PathVariable UUID cardId) {
        return deckService.setCommander(id, cardId);
    }

    @DeleteMapping("/{id}/cards/{cardId}/commander")
    public DeckCardResponse clearCommander(@PathVariable Long id, @PathVariable UUID cardId) {
        return deckService.clearCommander(id, cardId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deckService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
