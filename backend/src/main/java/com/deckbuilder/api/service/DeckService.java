package com.deckbuilder.api.service;

import com.deckbuilder.api.dto.CreateDeckRequest;
import com.deckbuilder.api.dto.DeckCardResponse;
import com.deckbuilder.api.dto.DeckDetailResponse;
import com.deckbuilder.api.dto.DeckSummaryResponse;
import com.deckbuilder.api.dto.CardResponse;
import com.deckbuilder.api.dto.OwnerResponse;
import com.deckbuilder.api.entity.Card;
import com.deckbuilder.api.entity.Deck;
import com.deckbuilder.api.entity.DeckCard;
import com.deckbuilder.api.entity.User;
import com.deckbuilder.api.repository.CardRepository;
import com.deckbuilder.api.repository.DeckCardRepository;
import com.deckbuilder.api.repository.DeckRepository;
import com.deckbuilder.api.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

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
    public void delete(Long deckId) {
        if (!decks.existsById(deckId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Deck not found");
        }
        decks.deleteById(deckId);
    }

    @Transactional
    public DeckCardResponse addCard(Long deckId, UUID cardId) {
        Deck deck = decks.findById(deckId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Deck not found"));
        Card card = cards.findById(cardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Card not found"));

        if (!"legal".equalsIgnoreCase(card.getLegalityCommander())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    card.getName() + " is not legal in Commander (" + card.getLegalityCommander() + ")");
        }

        deckCards.findByDeckId(deckId).stream()
                .filter(DeckCard::isCommander)
                .findFirst()
                .ifPresent(commanderEntry -> {
                    String commanderIdentity = commanderEntry.getCard().getColorIdentity();
                    if (!isWithinColorIdentity(card.getColorIdentity(), commanderIdentity)) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                card.getName() + " (" + card.getColorIdentity()
                                        + ") is outside your commander's color identity (" + commanderIdentity + ")");
                    }
                });

        Optional<DeckCard> existing = deckCards.findByDeckIdAndCardId(deckId, cardId);
        boolean isBasicLand = card.getTypeLine() != null && card.getTypeLine().contains("Basic Land");
        if (existing.isPresent() && !isBasicLand) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Commander is singleton — only one copy of " + card.getName() + " allowed");
        }

        DeckCard entry = existing
                .map(e -> {
                    e.setQuantity(e.getQuantity() + 1);
                    return e;
                })
                .orElseGet(() -> new DeckCard(deck, card, 1, false));

        entry = deckCards.save(entry);
        return new DeckCardResponse(CardResponse.from(card), entry.getQuantity(), entry.isCommander());
    }

    @Transactional
    public Optional<DeckCardResponse> removeCard(Long deckId, UUID cardId) {
        if (!decks.existsById(deckId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Deck not found");
        }
        DeckCard entry = deckCards.findByDeckIdAndCardId(deckId, cardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Card not in deck"));

        if (entry.getQuantity() > 1) {
            entry.setQuantity(entry.getQuantity() - 1);
            entry = deckCards.save(entry);
            return Optional.of(new DeckCardResponse(
                    CardResponse.from(entry.getCard()), entry.getQuantity(), entry.isCommander()));
        }

        deckCards.delete(entry);
        return Optional.empty();
    }

    @Transactional
    public DeckCardResponse setCommander(Long deckId, UUID cardId) {
        DeckCard target = deckCards.findByDeckIdAndCardId(deckId, cardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Card not in deck"));

        if (target.getCard().getTypeLine() == null
                || !target.getCard().getTypeLine().contains("Legendary Creature")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    target.getCard().getName() + " can't be a commander — must be a Legendary Creature");
        }

        List<DeckCard> all = deckCards.findByDeckId(deckId);
        for (DeckCard dc : all) {
            dc.setCommander(dc.getId().equals(target.getId()));
        }
        deckCards.saveAll(all);

        return new DeckCardResponse(CardResponse.from(target.getCard()), target.getQuantity(), true);
    }

    @Transactional
    public DeckCardResponse clearCommander(Long deckId, UUID cardId) {
        DeckCard target = deckCards.findByDeckIdAndCardId(deckId, cardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Card not in deck"));
        target.setCommander(false);
        target = deckCards.save(target);
        return new DeckCardResponse(CardResponse.from(target.getCard()), target.getQuantity(), false);
    }

    private static boolean isWithinColorIdentity(String cardIdentity, String commanderIdentity) {
        if (cardIdentity == null || cardIdentity.isEmpty()) {
            return true;
        }
        String allowed = commanderIdentity == null ? "" : commanderIdentity;
        for (char c : cardIdentity.toCharArray()) {
            if (allowed.indexOf(c) < 0) {
                return false;
            }
        }
        return true;
    }

    private DeckDetailResponse toDetail(Deck deck) {
        List<DeckCardResponse> entries = deck.getCards().stream()
                .map(dc -> new DeckCardResponse(
                        CardResponse.from(dc.getCard()),
                        dc.getQuantity(),
                        dc.isCommander()))
                .toList();
        return new DeckDetailResponse(deck.getId(), deck.getTitle(), deck.getDescription(),
                OwnerResponse.from(deck.getOwner()), entries);
    }
}
