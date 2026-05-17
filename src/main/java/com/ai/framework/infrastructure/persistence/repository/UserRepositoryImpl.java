package com.ai.framework.infrastructure.persistence.repository;

import com.ai.framework.domain.model.User;
import com.ai.framework.domain.repository.UserRepository;
import com.ai.framework.infrastructure.converter.UserConverter;
import com.ai.framework.infrastructure.persistence.dataobject.UserDO;
import com.ai.framework.infrastructure.persistence.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserMapper userMapper;

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(UserConverter.toDomain(userMapper.selectById(id)));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(UserConverter.toDomain(userMapper.selectByUsername(username)));
    }

    @Override
    public List<User> findAll() {
        return userMapper.selectAll().stream()
                .map(UserConverter::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public User save(User user) {
        UserDO dataObject = UserConverter.fromDomain(user);
        if (user.getId() == null) {
            userMapper.insert(dataObject);
            user.setId(dataObject.getId());
        } else {
            userMapper.updateById(dataObject);
        }
        return user;
    }

    @Override
    public int deleteById(Long id) {
        return userMapper.deleteById(id);
    }
}
