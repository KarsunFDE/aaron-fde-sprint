package com.deckbuilder.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "cards")
public class Card {

    /** Scryfall card id — assigned by the import, never generated locally. */
    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "mana_cost")
    private String manaCost;

    private Double cmc;

    @Column(name = "type_line")
    private String typeLine;

    @Column(name = "oracle_text")
    private String oracleText;

    @Column(name = "color_identity")
    private String colorIdentity;

    @Column(name = "legality_commander", nullable = false)
    private String legalityCommander;

    @Column(name = "image_uri")
    private String imageUri;

    protected Card() {
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManaCost() {
        return manaCost;
    }

    public Double getCmc() {
        return cmc;
    }

    public String getTypeLine() {
        return typeLine;
    }

    public String getOracleText() {
        return oracleText;
    }

    public String getColorIdentity() {
        return colorIdentity;
    }

    public String getLegalityCommander() {
        return legalityCommander;
    }

    public String getImageUri() {
        return imageUri;
    }
}
