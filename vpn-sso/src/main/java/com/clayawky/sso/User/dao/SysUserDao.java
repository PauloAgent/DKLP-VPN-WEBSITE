package com.clayawky.sso.User.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.clayawky.common.entity.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.context.annotation.Scope;

@Mapper
public interface SysUserDao extends BaseMapper<SysUserEntity> {
    @Select("select * from sys_user where username=#{username}")
    SysUserEntity findUserByUserName(String username);
}
