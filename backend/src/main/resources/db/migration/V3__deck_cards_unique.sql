ALTER TABLE deck_cards
    ADD CONSTRAINT uq_deck_cards_deck_card UNIQUE (deck_id, card_id);
