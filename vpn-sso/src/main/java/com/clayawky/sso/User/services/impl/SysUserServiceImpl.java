package com.clayawky.sso.User.services.impl;
import com.clayawky.common.constant.Constant;
import com.clayawky.common.entity.SysUserEntity;
import com.clayawky.common.entity.SysUserTokenEntity;
import com.clayawky.common.utils.UidGenerator;
import com.clayawky.sso.User.dao.SysUserDao;
import com.clayawky.sso.User.dao.SysUserTokenDao;
import com.clayawky.sso.User.services.SysUserService;
import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

@Service
public class SysUserServiceImpl implements SysUserService {
    @Autowired
    public SysUserDao userDao;
    @Autowired
    public SysUserTokenDao userTokenDao;
    @Autowired
    public com.clayawky.sso.User.oauth2.SysUserServiceToken SysUserServiceToken;//长久token
    @Autowired
    public com.clayawky.sso.User.oauth2.SysUserToken SysUserToken;//临时token
    @Override
    public Map sysUserRegistry(String username, String password, String mobile) {
        //用户的id生成（采用雪花算法）
        Long uid=new UidGenerator(1,2).nexId();
        //用户的临时token
       Map token=SysUserToken.generateUserToken(uid);
//       //用户的长久token
       String hash= SysUserServiceToken.buildJWT(username);
//        String hash= new SimpleHash("sha-256",
//                password,
//                ByteSource.Util.bytes(Long.toString(uid)),
//                1).toHex();
        //存入数据库
        SysUserEntity user=new SysUserEntity();
        String hashAlgorithmName = "SHA256";//加密方式//密码原值
        Object salt = ByteSource.Util.bytes( Arrays.toString(uid.toString().getBytes()));//盐值
        int hashIterations = 1024;//加密1024次
        password= String.valueOf(new SimpleHash(hashAlgorithmName,password,salt,hashIterations));
        user.setUsername(username).setPassword(password).setMobile(mobile).setUid(uid).setRole("user:consumer");
        //存入用户长久token到数据库
        SysUserTokenEntity userToken=new SysUserTokenEntity();
        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);//设置起时间
        cal.add(Calendar.YEAR, 1);//增加一年
        userToken.setToken(hash).setExpire_date(cal.getTime()).setCreate_date(new Date()).setUpdate_date(null).setUid(uid);
        //插入数据
        int tokenInsert=userTokenDao.insert(userToken);
        int count= userDao.insert(user);
        //返回值
        if(count>0&&tokenInsert>0){
            token.put(Constant.LONG_TOKEN_HEADER,hash);//存入长期token
            return token;
        }
        return null;
    }
}
