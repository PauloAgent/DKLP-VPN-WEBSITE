package com.clayawky.sso.User.services.realm;
import com.clayawky.common.entity.SysUserEntity;
import com.clayawky.sso.User.dao.SysUserDao;
import org.apache.shiro.authc.*;
import org.apache.shiro.authc.credential.CredentialsMatcher;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;

@Service
public class ShiroRealm extends AuthorizingRealm {
    @Autowired
    private SysUserDao sysUserDao;

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        SysUserEntity user=(SysUserEntity)principals.getPrimaryPrincipal();
        SimpleAuthorizationInfo info=new SimpleAuthorizationInfo();
        info.setRoles(Collections.singleton(user.getRole()));
        return info;
    }
    @Override
    public CredentialsMatcher getCredentialsMatcher() {
        HashedCredentialsMatcher cMatcher=new HashedCredentialsMatcher();
        cMatcher.setHashAlgorithmName(Sha256Hash.ALGORITHM_NAME);
        cMatcher.setHashIterations(1024);
        return cMatcher;
    }
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(
            AuthenticationToken token) throws AuthenticationException {
        UsernamePasswordToken uToken=(UsernamePasswordToken) token;
        String username=uToken.getUsername();
        SysUserEntity user=sysUserDao.findUserByUserName(username);
        System.out.println(user+" " + "1111111111");
        if(user==null)throw new UnknownAccountException();
        if(user.getStatus()==0)throw new LockedAccountException();
        ByteSource credentialsSalt=
                ByteSource.Util.bytes( Arrays.toString(user.getUid().toString().getBytes()));
        SimpleAuthenticationInfo info=new SimpleAuthenticationInfo(
                user,
                user.getPassword(),
                credentialsSalt,
                this.getName());
        return info;
    }
}
