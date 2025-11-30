package com.xzit.springbootninetestproject.tools;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.tools
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Component
public class JwtTokenUtils {

    private static final long EXPIRATION_TIME = 3600000; // 1小时：3600000毫秒
    private static final String ISSUER = "spring_boot_nine_test_project";


    /**
     * 下面的方法是通过Jws中的方法，配合RSA私钥，最终生成相应的数字签名token
     * @param userName 用户标识（账号）
     * @param claims 可以添加其他必要信息，但不要包含敏感数据：如密码
     * @return 返回token
     */
    public String generateToken(String userName , Map<String,Object> claims){
        if (claims == null) {
            claims = new HashMap<>();
        }

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userName)
                .setIssuer(ISSUER)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.RS256,RSAKeyGenerator.getPrivateKey())
                .compact();
    }

    //验证token并解析claims
    public Claims validateToken(String token){
        return Jwts.parser()
                .setSigningKey(RSAKeyGenerator.getPublicKey())
                .parseClaimsJws(token)
                .getBody();
    }

    //检查token是否过期
    public boolean isTokenExpired(String token){
        try {
            Claims claims = validateToken(token);
            return claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    //从token中获取用户名
    public String getUserNameFromToken(String token){
        Claims claims = validateToken(token);
        return claims.getSubject();
    }

}
