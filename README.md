# Identity Service

<p align="center">
    <strong>Microservice d'authentification de Public Jobs Lab</strong>
</p>

---

## Présentation

Le **Identity Service** est responsable de la gestion de l'authentification de la plateforme.

Il centralise notamment :

* l'inscription des utilisateurs ;
* la connexion ;
* la génération des JWT ;
* la gestion des Refresh Tokens ;
* la révocation des jetons ;
* la sécurité des sessions.

Ce dépôt ne contient que le microservice d'authentification.

L'orchestration de l'ensemble des microservices est assurée par le dépôt **platform**.

---

## Stack technique

<p align="center">
    <img src="https://img.shields.io/badge/Java-25-LTS?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
    <img src="https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
    <img src="https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
    <img src="https://img.shields.io/badge/Docker-Development-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker">
    <img src="https://img.shields.io/badge/gRPC-Protobuf-244C5A?style=for-the-badge&logo=grpc&logoColor=white" alt="gRPC">
</p>

---

## Prérequis

<p align="center">
    <img src="https://img.shields.io/badge/Git-Required-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
    <img src="https://img.shields.io/badge/Docker_Desktop-Required-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker Desktop">
</p>

Le projet est totalement conteneurisé.

Aucune installation locale de **Java**, **Maven**, **gRPC** ou de tout autre outil de développement n'est nécessaire.

---

## GitHub Packages

Le projet utilise des dépendances publiées sur **GitHub Packages**.

Avant de démarrer l'environnement de développement, créez les variables d'environnement suivantes sur votre machine :

```text
GITHUB_USERNAME=<your-github-username>
GITHUB_TOKEN=<your-personal-access-token>
```

Le token GitHub doit disposer des autorisations permettant de télécharger les packages Maven.

L'environnement configure automatiquement Maven à partir de ces variables.

---

## Démarrage

Clonez le dépôt :

```bash
git clone https://github.com/public-jobs-lab/identity-service.git
cd identity-service
```

### Environnement de développement

Le projet fournit un environnement de développement entièrement conteneurisé basé sur Docker.

Il peut être utilisé avec n'importe quel IDE compatible avec les Dev Containers ou directement en ligne de commande.

Démarrez l'environnement :

```bash
docker compose -f .devcontainer/compose.yaml up --build
```

Une fois le conteneur démarré, lancez l'application :

```bash
mvn spring-boot:run
```

Pour arrêter l'environnement :

```bash
docker compose -f .devcontainer/compose.yaml down
```

Les dépendances Maven ainsi que le dossier `target` sont conservés dans des volumes Docker afin d'améliorer les performances entre les redémarrages.

---

## Accès aux services

Une fois l'application démarrée :

### API HTTP

```text
http://localhost:8081
```

### Serveur gRPC

```text
localhost:9090
```

Les contrats Protobuf sont disponibles dans :

```text
src/main/proto/
```

L'environnement de développement fournit également l'outil `grpcurl` permettant de tester les services gRPC.

---

## Vérification

Une fois l'environnement démarré :

```bash
java --version
```

```bash
mvn --version
```

```bash
grpcurl --version
```

```bash
mvn test
```

Si ces commandes s'exécutent correctement, l'environnement est prêt pour le développement.

---

## Documentation

Toute la documentation du microservice est disponible dans le dossier :

```text
docs/
```

Elle sera enrichie progressivement au fil du développement.

---

## Philosophie

Le projet suit les principes suivants :

* Docker First
* Microservice autonome
* Domain-Driven Design (DDD)
* Clean Architecture
* You Aren't Gonna Need It (YAGNI)
* Conventional Commits
* Tests systématiques
* Documentation synchronisée avec le code

---

## Licence

Distribué sous licence MIT.