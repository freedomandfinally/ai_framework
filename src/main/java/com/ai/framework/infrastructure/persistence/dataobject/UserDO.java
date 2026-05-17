package com.ai.framework.infrastructure.persistence.dataobject;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDO {

    private Long id;
    private String username;
    private String email;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
