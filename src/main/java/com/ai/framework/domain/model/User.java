package com.ai.framework.domain.model;

import java.time.LocalDateTime;

import lombok.Getter;

@Getter
public class User {

    private Long id;
    private String username;
    private String email;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static User create(String username, String email) {
        User user = new User();
        user.username = username;
        user.email = email;
        user.status = UserStatus.ACTIVE.getCode();
        user.createdAt = LocalDateTime.now();
        user.updatedAt = LocalDateTime.now();
        return user;
    }

    public static User restore(Long id, String username, String email,
                               Integer status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        User user = new User();
        user.id = id;
        user.username = username;
        user.email = email;
        user.status = status;
        user.createdAt = createdAt;
        user.updatedAt = updatedAt;
        return user;
    }

    public boolean isValid() {
        return UserStatus.fromCode(status) == UserStatus.ACTIVE;
    }

    public void markDeleted() {
        this.status = UserStatus.DELETED.getCode();
        this.updatedAt = LocalDateTime.now();
    }

    void setId(Long id) {
        this.id = id;
    }

    public enum UserStatus {
        ACTIVE(1),
        DELETED(0);

        private final int code;

        UserStatus(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static UserStatus fromCode(Integer code) {
            for (UserStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            return null;
        }
    }
}
