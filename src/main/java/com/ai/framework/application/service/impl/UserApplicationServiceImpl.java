package com.ai.framework.application.service.impl;

import com.ai.framework.application.command.UserCreateCommand;
import com.ai.framework.application.query.UserListQuery;
import com.ai.framework.application.service.UserApplicationService;
import com.ai.framework.common.BusinessException;
import com.ai.framework.domain.model.User;
import com.ai.framework.domain.repository.UserRepository;
import com.ai.framework.domain.service.UserDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserApplicationServiceImpl implements UserApplicationService {

    private final UserRepository userRepository;
    private final UserDomainService userDomainService;

    @Override
    public User getById(Long id) {
        return userDomainService.requireExists(id);
    }

    @Override
    public List<User> list(UserListQuery query) {
        return userRepository.findAll();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User create(UserCreateCommand command) {
        userDomainService.checkUsernameUnique(command.getUsername());
        User user = User.create(command.getUsername(), command.getEmail());
        return userRepository.save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        int affected = userRepository.deleteById(id);
        if (affected == 0) {
            throw new BusinessException(404, "user not found");
        }
    }
}
