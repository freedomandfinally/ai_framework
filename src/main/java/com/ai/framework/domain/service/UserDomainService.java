package com.ai.framework.domain.service;

import com.ai.framework.common.BusinessException;
import com.ai.framework.domain.model.User;
import com.ai.framework.domain.repository.UserRepository;

public class UserDomainService {

    private final UserRepository userRepository;

    public UserDomainService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void checkUsernameUnique(String username) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new BusinessException("username already exists");
        }
    }

    public User requireExists(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "user not found"));
    }
}
