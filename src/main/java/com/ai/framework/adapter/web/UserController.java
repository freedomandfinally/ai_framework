package com.ai.framework.adapter.web;

import com.ai.framework.application.command.UserCreateCommand;
import com.ai.framework.application.query.UserListQuery;
import com.ai.framework.application.service.UserApplicationService;
import com.ai.framework.common.Result;
import com.ai.framework.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserApplicationService userApplicationService;

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.ok(userApplicationService.getById(id));
    }

    @GetMapping
    public Result<List<User>> list() {
        return Result.ok(userApplicationService.list(new UserListQuery()));
    }

    @PostMapping
    public Result<User> create(@Valid @RequestBody UserCreateCommand command) {
        return Result.ok(userApplicationService.create(command));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userApplicationService.delete(id);
        return Result.ok();
    }
}
