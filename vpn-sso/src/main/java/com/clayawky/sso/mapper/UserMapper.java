package com.clayawky.sso.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.clayawky.common.entity.SysUserEntity;
import org.apache.catalina.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<SysUserEntity>{
    /**
     * 用户注册
     * 账号，密码，token
     * **/
     int  insertUser(SysUserEntity user);
}
