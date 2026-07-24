package com.deckbuilder.api.dto;

import com.deckbuilder.api.entity.User;

public record OwnerResponse(Long id, String username) {

    public static OwnerResponse from(User user) {
        return new OwnerResponse(user.getId(), user.getUsername());
    }
}
