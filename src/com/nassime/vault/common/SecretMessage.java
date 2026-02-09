package com.nassime.vault.common;
import java.io.Serializable;

/** Objet de transfert de données sécurisé. */
public class SecretMessage implements Serializable {
    public String label;
    public byte[] encryptedContent;
    
    public SecretMessage(String label, byte[] content) {
        this.label = label;
        this.encryptedContent = content;
    }
}
