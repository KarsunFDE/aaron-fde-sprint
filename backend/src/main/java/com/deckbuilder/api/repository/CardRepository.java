package com.deckbuilder.api.repository;

import com.deckbuilder.api.entity.Card;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CardRepository extends JpaRepository<Card, UUID> {

    Page<Card> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Card> findByNameContainingIgnoreCaseOrTypeLineContainingIgnoreCase(
            String name, String typeLine, Pageable pageable);
}
