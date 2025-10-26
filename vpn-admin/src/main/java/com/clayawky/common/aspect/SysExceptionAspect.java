package com.clayawky.common.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.reflect.MethodSignature;
@Slf4j
public class SysExceptionAspect {
    @AfterThrowing(value="bean(sysUserServiceImpl)",throwing = "ex")
    public void doLogException(JoinPoint jp, Exception ex) throws NoSuchMethodException, SecurityException {
        MethodSignature ms=(MethodSignature)jp.getSignature();
        Class<?> targetClass=jp.getTarget().getClass();
        String methodName=targetClass.getName()+"."+ms.getName();
        log.error("SysExceptionAspect---> {}'s exception {} ",methodName,ex.getMessage());
    }
}
