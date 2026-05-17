package com.ai.framework.domain.repository;

import com.ai.framework.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    List<User> findAll();

    User save(User user);

    int deleteById(Long id);
}
