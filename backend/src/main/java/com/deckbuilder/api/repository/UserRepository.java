package com.deckbuilder.api.repository;

import com.deckbuilder.api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
