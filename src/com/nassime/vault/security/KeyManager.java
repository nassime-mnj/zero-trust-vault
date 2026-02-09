package com.nassime.vault.security;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/** Gestionnaire de clés cryptographiques AES-256. */
public class KeyManager {
    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        return keyGen.generateKey();
    }
}
