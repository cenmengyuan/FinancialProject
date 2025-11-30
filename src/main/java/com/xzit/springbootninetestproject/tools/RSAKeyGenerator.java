package com.xzit.springbootninetestproject.tools;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.tools
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
public class RSAKeyGenerator {

    private static RSAPrivateKey PRIVATE_KEY;
    private static RSAPublicKey PUBLIC_KEY;

    static {
        try {
            //设置生成非对称加密：RSA类型的密钥对，在身份认证下的场景
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            //设置<=2KB大小的非对称加密的密钥生成器
            keyPairGenerator.initialize(2048);
            //生成密钥对
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            //生成私钥和公钥
            PRIVATE_KEY = (RSAPrivateKey) keyPair.getPrivate();
            PUBLIC_KEY = (RSAPublicKey) keyPair.getPublic();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("生成RSA密钥对失败: ",e);
        }
    }

    public static RSAPrivateKey getPrivateKey() {
        return PRIVATE_KEY;
    }

    public static RSAPublicKey getPublicKey() {
        return PUBLIC_KEY;
    }

}
