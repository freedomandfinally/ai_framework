package com.ai.framework.application.service;

import com.ai.framework.application.command.UserCreateCommand;
import com.ai.framework.application.query.UserListQuery;
import com.ai.framework.domain.model.User;

import java.util.List;

public interface UserApplicationService {

    User getById(Long id);

    List<User> list(UserListQuery query);

    User create(UserCreateCommand command);

    void delete(Long id);
}
