package com.clayawky.common.aspect;

import com.clayawky.common.entity.SysUserTokenEntity;
import com.clayawky.common.exception.TokenException;
import com.clayawky.common.utils.JsonUtils;
import com.nimbusds.jwt.SignedJWT;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import redis.clients.jedis.JedisCluster;
import redis.clients.jedis.JedisSharding;

import java.lang.reflect.Method;
import java.util.Objects;

@Aspect
@Component
@Slf4j
public class SysTokenAspect {
    public JedisCluster jedis;

    @Autowired
    public void setJedis(JedisCluster jedis) {
        this.jedis = jedis;
    }

    @Pointcut("@annotation(com.clayawky.common.annotation.FindToken)")
    public void doGetToken() {
    }

    @Around("doGetToken()")
    public Object doAround(ProceedingJoinPoint jp) throws Throwable {
        Class<?> targetCls = jp.getTarget().getClass();
        MethodSignature ms = (MethodSignature) jp.getSignature();
        Method targetMethod = targetCls.getDeclaredMethod(ms.getName(), ms.getParameterTypes());
        log.info("targetMethod=" + targetMethod);
        String key = (String) jp.getArgs()[0];
        log.info("token=" + key);
        SignedJWT jwt = SignedJWT.parse(key);
        Object userId = jwt.getJWTClaimsSet().getClaim("userId");
        if (Objects.isNull(userId)) {
            throw new TokenException(key, "账号id为空");
        }
        String cacheData = jedis.get(String.valueOf(userId));
        if (Objects.isNull(cacheData)) {
            log.warn("缓存中心未找到数据！可能是已经过期，正在尝试采用jwt解析验证！");
            return jp.proceed();
        }
        SysUserTokenEntity token = JsonUtils.toObject(cacheData, SysUserTokenEntity.class);
        if (key.equals(token.getToken())) return true;
        log.warn("缓存中心数据不匹配！正在尝试采用jwt解析验证！");
        return jp.proceed();
    }
}
