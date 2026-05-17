package com.ai.framework.infrastructure.converter;

import com.ai.framework.domain.model.User;
import com.ai.framework.infrastructure.persistence.dataobject.UserDO;

public final class UserConverter {

    private UserConverter() {}

    public static User toDomain(UserDO source) {
        if (source == null) {
            return null;
        }
        return User.restore(
                source.getId(),
                source.getUsername(),
                source.getEmail(),
                source.getStatus(),
                source.getCreatedAt(),
                source.getUpdatedAt()
        );
    }

    public static UserDO fromDomain(User source) {
        if (source == null) {
            return null;
        }
        UserDO dataObject = new UserDO();
        dataObject.setId(source.getId());
        dataObject.setUsername(source.getUsername());
        dataObject.setEmail(source.getEmail());
        dataObject.setStatus(source.getStatus());
        dataObject.setCreatedAt(source.getCreatedAt());
        dataObject.setUpdatedAt(source.getUpdatedAt());
        return dataObject;
    }
}
