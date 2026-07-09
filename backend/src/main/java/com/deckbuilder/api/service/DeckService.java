package com.deckbuilder.api.service;

import com.deckbuilder.api.dto.CreateDeckRequest;
import com.deckbuilder.api.dto.DeckCardResponse;
import com.deckbuilder.api.dto.DeckDetailResponse;
import com.deckbuilder.api.dto.DeckSummaryResponse;
import com.deckbuilder.api.dto.CardResponse;
import com.deckbuilder.api.entity.Card;
import com.deckbuilder.api.entity.Deck;
import com.deckbuilder.api.entity.DeckCard;
import com.deckbuilder.api.entity.User;
import com.deckbuilder.api.repository.CardRepository;
import com.deckbuilder.api.repository.DeckCardRepository;
import com.deckbuilder.api.repository.DeckRepository;
import com.deckbuilder.api.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DeckService {

    private final DeckRepository decks;
    private final DeckCardRepository deckCards;
    private final CardRepository cards;
    private final UserRepository users;

    public DeckService(DeckRepository decks, DeckCardRepository deckCards,
                       CardRepository cards, UserRepository users) {
        this.decks = decks;
        this.deckCards = deckCards;
        this.cards = cards;
        this.users = users;
    }

    @Transactional(readOnly = true)
    public List<DeckSummaryResponse> list() {
        return decks.findSummaries();
    }

    @Transactional(readOnly = true)
    public Optional<DeckDetailResponse> detail(Long id) {
        return decks.findById(id).map(this::toDetail);
    }

    @Transactional
    public DeckDetailResponse create(CreateDeckRequest request) {
        // Single seeded user until auth lands in Phase 3
        User owner = users.findById(1L).orElseThrow();
        Deck deck = decks.save(new Deck(owner, request.title(), request.description()));
        return toDetail(deck);
    }

    @Transactional
    public DeckCardResponse addCard(Long deckId, UUID cardId) {
        Deck deck = decks.findById(deckId).orElseThrow();
        Card card = cards.findById(cardId).orElseThrow();

        DeckCard entry = deckCards.findByDeckIdAndCardId(deckId, cardId)
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + 1);
                    return existing;
                })
                .orElseGet(() -> new DeckCard(deck, card, 1, false));

        entry = deckCards.save(entry);
        return new DeckCardResponse(CardResponse.from(card), entry.getQuantity(), entry.isCommander());
    }

    private DeckDetailResponse toDetail(Deck deck) {
        List<DeckCardResponse> entries = deck.getCards().stream()
                .map(dc -> new DeckCardResponse(
                        CardResponse.from(dc.getCard()),
                        dc.getQuantity(),
                        dc.isCommander()))
                .toList();
        return new DeckDetailResponse(deck.getId(), deck.getTitle(), deck.getDescription(),
                deck.getOwner(), entries);
    }
}
