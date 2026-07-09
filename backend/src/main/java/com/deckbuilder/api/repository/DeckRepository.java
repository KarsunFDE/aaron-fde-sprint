package com.deckbuilder.api.repository;

import com.deckbuilder.api.dto.DeckSummaryResponse;
import com.deckbuilder.api.entity.Deck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DeckRepository extends JpaRepository<Deck, Long> {

    @Query("""
            select new com.deckbuilder.api.dto.DeckSummaryResponse(
                d.id, d.title, d.description,
                (select coalesce(sum(dc.quantity), 0L) from DeckCard dc where dc.deck = d))
            from Deck d
            order by d.id
            """)
    List<DeckSummaryResponse> findSummaries();
}
