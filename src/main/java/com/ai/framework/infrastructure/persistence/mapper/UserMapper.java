package com.ai.framework.infrastructure.persistence.mapper;

import com.ai.framework.infrastructure.persistence.dataobject.UserDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    UserDO selectById(@Param("id") Long id);

    UserDO selectByUsername(@Param("username") String username);

    List<UserDO> selectAll();

    int insert(UserDO dataObject);

    int updateById(UserDO dataObject);

    int deleteById(@Param("id") Long id);
}
