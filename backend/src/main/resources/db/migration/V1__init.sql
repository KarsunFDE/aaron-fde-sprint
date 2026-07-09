CREATE TABLE users (
    id            BIGSERIAL PRIMARY KEY,
    username      VARCHAR(64)  NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL
);

CREATE TABLE cards (
    id                 UUID PRIMARY KEY,
    name               VARCHAR(255) NOT NULL,
    mana_cost          VARCHAR(64),
    cmc                DOUBLE PRECISION,
    type_line          VARCHAR(255),
    oracle_text        TEXT,
    color_identity     VARCHAR(8),
    legality_commander VARCHAR(16) NOT NULL DEFAULT 'legal',
    image_uri          TEXT
);

CREATE TABLE decks (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users (id),
    title       VARCHAR(120) NOT NULL,
    description TEXT
);

CREATE TABLE deck_cards (
    id           BIGSERIAL PRIMARY KEY,
    deck_id      BIGINT  NOT NULL REFERENCES decks (id) ON DELETE CASCADE,
    card_id      UUID    NOT NULL REFERENCES cards (id),
    quantity     INT     NOT NULL DEFAULT 1,
    is_commander BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE INDEX idx_deck_cards_deck ON deck_cards (deck_id);
