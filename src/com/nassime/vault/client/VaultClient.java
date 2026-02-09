package com.nassime.vault.client;

import com.nassime.vault.security.*;
import com.nassime.vault.common.SecretMessage;
import java.io.*;
import java.net.Socket;
import javax.crypto.SecretKey;

public class VaultClient {
    public static void main(String[] args) {
        System.out.println("[INFO] Initialisation du client de transmission sécurisée...");
        
        try (Socket socket = new Socket("localhost", 8888);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {
            
            // 1. Génération de clé de session (AES-256)
            SecretKey key = KeyManager.generateKey();
            
            // 2. Préparation du Payload (Données JSON simulées)
            String payload = "{\"user_id\": 1042, \"role\": \"ADMIN\", \"access_token\": \"xkq-secure-99\"}";
            byte[] encrypted = EncryptionEngine.encrypt(payload, key);
            
            // 3. Encapsulation et Envoi
            SecretMessage msg = new SecretMessage("AUTH_DATA_PACKET_V1", encrypted);
            out.writeObject(msg);
            
            System.out.println("[NETWORK] Connexion établie sur le port 8888.");
            System.out.println("[SEC] Payload chiffré (AES-GCM) transmis avec succès au serveur.");
            
        } catch (Exception e) {
            System.out.println("[ERREUR] Échec de la connexion au serveur distant.");
        }
    }
}
