# 🛡️ Zero-Trust Java Vault

> **Projet d'architecture logicielle sécurisée (PoC)**
> *Conçu par Nassime MOUNJI - Étudiant Ingénieur EPITA*

---

### 🎯 L'Objectif
Ce projet démontre comment sécuriser des échanges de données critiques entre un client et un serveur **sans utiliser de frameworks externes** (comme Spring Security). L'objectif est de maîtriser la chaîne de sécurité "from scratch" en Java pur.

### ⚙️ Stack Technique
* **Langage :** Java (Standard Edition).
* **Réseau :** Sockets TCP synchrones (`java.net`).
* **Sécurité :** AES-256 en mode **GCM** (Galois/Counter Mode).
* **Architecture :** Client-Serveur "Zero-Trust" (le serveur ne fait confiance à aucune donnée brute).

---

### 🚀 Comment lancer le projet ?

Pas besoin de Maven ou Gradle. Tout fonctionne avec le compilateur natif pour un maximum de légèreté.

#### 1. Compilation
Compilez l'ensemble des modules (Client, Serveur, Security, Common) en une seule commande :
```bash
javac -cp src src/com/nassime/vault/server/VaultServer.java \
              src/com/nassime/vault/client/VaultClient.java \
              src/com/nassime/vault/common/*.java \
              src/com/nassime/vault/security/*.java