package com.deckbuilder.api.repository;

import com.deckbuilder.api.entity.DeckCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeckCardRepository extends JpaRepository<DeckCard, Long> {

    Optional<DeckCard> findByDeckIdAndCardId(Long deckId, UUID cardId);

    List<DeckCard> findByDeckId(Long deckId);
}
