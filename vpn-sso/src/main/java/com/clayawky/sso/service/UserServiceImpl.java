package com.clayawky.sso.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.clayawky.common.entity.SysUserEntity;
import com.clayawky.sso.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 需要根据参数,查询数据库.
     * type:1 username、2 phone、3 email
     * 返回值:      true用户已存在，false用户不存在，
     */
    @Override
    public Boolean checkUser(String param, Integer type) {
        //String column = type==1?"username":(type==2?"phone":"email");
        Map<Integer,String> map = new HashMap<Integer, String>();
        map.put(1, "username");
        map.put(2, "phone");
        map.put(3, "email");
        QueryWrapper<SysUserEntity> queryWrapper = new QueryWrapper<SysUserEntity>();
        queryWrapper.eq(map.get(type), param);
        long count = userMapper.selectCount(queryWrapper);
        return count==0?false:true;
    }
}
