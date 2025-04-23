package com.newland.modules.tdas.utils;

import org.apache.commons.codec.binary.Base64;
import org.fty.web.base.util.ISOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class MacUtils {

    private static final Logger logger = LoggerFactory.getLogger(com.newland.modules.tdas.utils.MacUtils.class);

    private static final Integer BLOCK_SIZE = 16;

    public static String genHMac256Key(){
        return genMacKey("HmacSHA256");
    }

    public static String genMacKey(String alg){
        KeyGenerator keyGenerator = null;
        try {
            keyGenerator = KeyGenerator.getInstance(alg);
            SecretKey secretKey = keyGenerator.generateKey();
            return Base64.encodeBase64URLSafeString(secretKey.getEncoded());
        } catch (NoSuchAlgorithmException e) {
            logger.error("生成MAC密钥失败",e);
        }
        return null;
    }

    public static String mac(byte[] data, SecretKey key){
        Mac mac = null;
        try {
            mac = Mac.getInstance("HmacSHA256");
            mac.init(key);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        byte[] signature = mac.doFinal(data);
        return Base64.encodeBase64String(signature);
    }

    public static String mac(byte[] data, String keyCodedBase64) {
        byte[] keyBytes = Base64.decodeBase64(keyCodedBase64);
        SecretKey secretKey = new SecretKeySpec(keyBytes, "HmacSHA256");

        return mac(data, secretKey);
    }

    public static String genMac(byte[] contentByte, byte[] key){
        byte[] seed = new byte[BLOCK_SIZE];

        Arrays.fill(seed, (byte)0x00);

        for (int i=0; i<contentByte.length ;i+=BLOCK_SIZE ){
            if ( (contentByte.length-i)< BLOCK_SIZE ){
                byte[] tmpBytes = new byte[BLOCK_SIZE];
                Arrays.fill(tmpBytes, (byte)0x00);
                System.arraycopy ( contentByte, i, tmpBytes, 0, contentByte.length - i );

                for (int j=0; j<BLOCK_SIZE; j++){
                    seed[j] ^= tmpBytes[j];
                }
            }else {
                for (int j=0;j<BLOCK_SIZE ;j++ ){
                    seed[j] ^= contentByte[i+j];
                }
            }
            try {
                seed = AESEncrypt.encrypt(seed, key, AESEncrypt.AES_ALG_ECB_NoPadding);
            } catch (GeneralSecurityException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        return ISOUtils.hexString(seed,0,4);
    }

}
