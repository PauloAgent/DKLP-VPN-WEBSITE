package com.clayawky.sso.User.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.clayawky.common.entity.SysUserTokenEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserTokenDao extends BaseMapper<SysUserTokenEntity> {
}
