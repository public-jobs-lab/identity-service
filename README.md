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
</p>

---

## Prérequis

<p align="center">
    <img src="https://img.shields.io/badge/Git-Required-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
    <img src="https://img.shields.io/badge/Docker_Desktop-Required-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker Desktop">
</p>

Le projet est totalement conteneurisé.

Aucune installation locale de **Java** ou de **Maven** n'est nécessaire.

---

## Démarrage

Clonez le dépôt :

```bash
git clone https://github.com/public-jobs-lab/identity-service.git
```

### Visual Studio Code (optionnel)

Le projet est compatible avec les **Dev Containers**.

1. Installer l'extension **Dev Containers**.
2. Ouvrir le dépôt avec Visual Studio Code.
3. Exécuter :

```text
Dev Containers: Rebuild and Reopen in Container
```

L'environnement de développement sera automatiquement configuré.

### Autres IDE

Le projet reste indépendant de l'éditeur utilisé.

Vous pouvez utiliser IntelliJ IDEA, Eclipse ou tout autre IDE Java compatible avec Docker.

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
mvn test
```

Si les tests passent, l'environnement est correctement configuré.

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
