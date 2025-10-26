package com.clayawky.sso.User.oauth2;

import com.clayawky.common.annotation.FindToken;
import com.clayawky.common.constant.Constant;
import com.clayawky.common.entity.SysUserTokenEntity;
import com.clayawky.common.exception.TokenException;
import com.clayawky.common.utils.JsonUtils;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import redis.clients.jedis.JedisSharding;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


@Component
public class SysUserToken {
    private static RSAKey rsaKey;
    private static RSAKey publicRsaKey;
    public static final long EXPIRE_TIME = 1000*2000;
    public static RSAKey getKey() throws JOSEException {
        RSAKeyGenerator rsaKeyGenerator = new RSAKeyGenerator(2048);
        return rsaKeyGenerator.generate();
    }
    static {
        try {
            rsaKey = new RSAKeyGenerator(2048).generate();
            publicRsaKey = rsaKey.toPublicJWK();
        } catch (JOSEException e) {
            e.printStackTrace();
        }
    }
   @Autowired(required = false)
   public JedisSharding jedis;
    public Map generateUserToken(Long userId)  {
        Date now =new Date();
        SysUserTokenEntity token =new SysUserTokenEntity();
        try {
            RSASSASigner rsassaSigner = new RSASSASigner(rsaKey);
            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                    .subject("SysUserToken")
                    .issuer("https://clayawky.com:8082")
                    .expirationTime(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                    .claim("userId",userId)
                    .build();
            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.RS256), claimsSet);
            signedJWT.sign(rsassaSigner);
            token.setCreate_date(now).setExpire_date( new Date(now.getTime()+EXPIRE_TIME)).setUid(userId).setToken(signedJWT.serialize());
            jedis.setex(String.valueOf(userId), 2000, JsonUtils.toJSON(token));
            Map<String,Object> map =new HashMap<>(4);
            map.put(Constant.TOKEN_HEADER,token.getToken());//存入token
            map.put("expire_date",token.getExpire_date());//存入过期时间
            map.put("create_date",now);//存入创建时间
            return map;
        } catch (JOSEException e) {
            e.printStackTrace();
        }
        return null;
    }
    //验证token是否过期
    @FindToken()
    public  Boolean volidToken(String token)  {
        try {
            SignedJWT jwt = SignedJWT.parse(token);
            RSASSAVerifier rsassaVerifier = new RSASSAVerifier(publicRsaKey);
            if (new Date().after(jwt.getJWTClaimsSet().getExpirationTime())) {
                throw new TokenException(token,"Token 已过期");
            }
            Object userId = jwt.getJWTClaimsSet().getClaim("userId");
            if (Objects.isNull(userId)){
                throw new TokenException(token, "账号id为空");
            }
            if (!jwt.verify(rsassaVerifier)) {
                throw new TokenException(token, "Token 无效");
            }
            return true;
        } catch (Exception e) {
         e.printStackTrace();
        }
    return false;
}
}
