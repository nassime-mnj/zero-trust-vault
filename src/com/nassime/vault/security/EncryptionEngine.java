package com.nassime.vault.security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/** Moteur de chiffrement AES-GCM (Authenticated Encryption). */
public class EncryptionEngine {
    private static final int GCM_IV_LENGTH = 12;
    private static final int T_LEN = 128;

    public static byte[] encrypt(String data, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        byte[] iv = new byte[GCM_IV_LENGTH];
        new SecureRandom().nextBytes(iv);
        
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(T_LEN, iv));
        byte[] cipherText = cipher.doFinal(data.getBytes());
        
        return ByteBuffer.allocate(iv.length + cipherText.length)
                .put(iv).put(cipherText).array();
    }
}
