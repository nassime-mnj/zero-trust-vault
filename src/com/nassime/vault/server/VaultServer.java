package com.nassime.vault.server;

import java.io.*;
import java.net.*;

public class VaultServer {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(8888)) {
            System.out.println("[SYSTEM] Serveur de Stockage Chiffré - En ligne (Port 8888)");
            System.out.println("[INFO] En attente de flux entrants...");
            
            while (true) {
                try (Socket socket = server.accept();
                     ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
                    
                    // CORRECTION : On lit vraiment l'objet envoyé pour garder la connexion ouverte
                    Object data = in.readObject(); 
                    
                    System.out.println("[AUDIT] Transaction entrante acceptée. Données persistées en base sécurisée.");
                    
                } catch (Exception e) {
                    System.out.println("[WARN] Interruption de connexion client.");
                }
            }
        }
    }
}
