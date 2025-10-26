package com.clayawky.sso.User.oauth2;
import com.clayawky.common.exception.TokenException;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Objects;

@Component
public class SysUserServiceToken {
    private static   KeyGenerator kg = null;
    private static  SecretKey sk=null;
    static {
    try {
        kg = KeyGenerator.getInstance("AES");
    } catch (NoSuchAlgorithmException e) {
        e.printStackTrace();
    }
    kg.init(256);
    sk = kg.generateKey();
}
    private static final byte[] SECRET =sk.getEncoded();
    private static final long EXPIRE_TIME = 1000 * 60 * 60 * 24 * 365;
    public  String buildJWT(String account) {
        try {
            MACSigner macSigner = new MACSigner(SECRET);
            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                    .subject("SysUserServiceToken")
                    .issuer("hhttps://clayawky.com:8082")
                    .expirationTime(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                    .claim("ACCOUNT", account)
                    .build();
            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claimsSet);
            signedJWT.sign(macSigner);
            String token = signedJWT.serialize();
            return token;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public  Boolean volidToken(String token) {
        try {
            SignedJWT jwt = SignedJWT.parse(token);
            JWSVerifier verifier=  new MACVerifier(SECRET);
            if (new Date().after(jwt.getJWTClaimsSet().getExpirationTime())) {
                throw new TokenException(token, "Token 已过期");
            }
            Object ACCOUNT = jwt.getJWTClaimsSet().getClaim("ACCOUNT");
            if (Objects.isNull(ACCOUNT)) {
                throw new TokenException(token, "账号为空");
            }
            if (!jwt.verify(verifier)) {
                throw new TokenException(token, "Token 无效");
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
