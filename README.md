# 🚀 TP26 : Architecture Microservices Résiliente et Observable

Bienvenue dans le dépôt du **TP26**. Ce projet illustre la mise en œuvre de microservices avec **Spring Boot**, en mettant l'accent sur la **résilience** (via Resilience4j) et l'**observabilité**, le tout orchestré par **Docker**.

---

## 🏗️ Architecture du Système

Le projet est composé de deux microservices principaux qui collaborent pour fournir une expérience utilisateur fluide, même en cas de défaillance partielle.

| Service | Description | Port Local |
| :--- | :--- | :--- |
| **`book-service`** | 📚 Gère le catalogue de livres et sollicite les tarifs. | `8081` |
| **`pricing-service`** | 💰 Fournit les prix dynamiques pour chaque ouvrage. | `8082` |

### Flux de Communication
Le `book-service` appelle le `pricing-service` via HTTP. Pour garantir la continuité de service, il intègre des mécanismes de **Retry** et de **Circuit Breaker**.

---

## ✨ Points Clés du Projet

- **Résilience avec Resilience4j** : Implémentation de patterns de tolérance aux pannes (Retries, Circuit Breakers).
- **Conteneurisation Complète** : Déploiement simplifié grâce à des Dockerfiles optimisés et Docker Compose.
- **Observabilité** : Monitorage des métriques et de la santé des services (via Spring Actuator).
- **Configuration Dynamique** : Utilisation de profils Spring pour l'environnement Docker.

---

## 🛠️ Stack Technologique

- ![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white) **Java 17+**
- ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white) **Spring Boot 3.x**
- ![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white) **Docker & Docker Compose**
- ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white) **Maven**
- ![Resilience4j](https://img.shields.io/badge/Resilience4j-FF5722?style=for-the-badge) **Résilience & Fallback**

---

## 🚀 Installation et Lancement

### Prérequis
- [Docker Desktop](https://www.docker.com/products/docker-desktop)
- Un terminal (PowerShell, Bash, etc.)

### Étapes rapides

1. **Compilation et Packaging** (Optionnel si vous utilisez le build Docker) :
   ```bash
   # Depuis la racine de chaque service
   mvn clean package -DskipTests
   ```

2. **Lancer avec Docker Compose** :
   ```bash
   docker-compose up --build
   ```

3. **Vérification** :
   - Book Service : [http://localhost:8081](http://localhost:8081)
   - Pricing Service : [http://localhost:8082](http://localhost:8082)

---

## 📂 Organisation du Code

```bash
.
├── book-service/      # Service de gestion (Client Resilience4j)
├── pricing-service/   # Service fournisseur de prix
└── docker-compose.yml # Orchestration des conteneurs
```

---

## 👤 Auteur

- **Projet TP26** - Réalisé par [Votre Nom/Clowder]
- Date : 2026

---
*Ce projet fait partie d'une série de travaux pratiques sur les architectures modernes.*