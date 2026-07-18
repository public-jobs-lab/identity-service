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

## GitHub Packages

Le projet utilise des dépendances publiées sur **GitHub Packages**.

Avant d'ouvrir le Dev Container, créez les variables d'environnement suivantes sur votre machine :

```text
GITHUB_USERNAME=<your-github-username>
GITHUB_TOKEN=<your-personal-access-token>
```

Le token GitHub doit disposer des autorisations permettant de télécharger les packages Maven.

Le Dev Container configure automatiquement Maven à partir de ces variables.

---

## Démarrage

Clonez le dépôt :

```bash
git clone https://github.com/public-jobs-lab/identity-service.git
cd identity-service
```

### Docker

Le projet peut être démarré avec Docker, indépendamment de l’éditeur utilisé :

```bash
docker compose -f .devcontainer/compose.yaml up --build
```

L’API est ensuite accessible à l’adresse suivante :

```text
http://localhost:8081
```

Pour arrêter l’environnement :

```bash
docker compose -f .devcontainer/compose.yaml down
```

Les dépendances Maven et les fichiers générés dans `target` sont conservés dans des volumes Docker afin d’améliorer les performances entre les redémarrages.

### Visual Studio Code

Le projet est compatible avec les Dev Containers.

1. Installez l’extension **Dev Containers**.
2. Ouvrez le dépôt avec Visual Studio Code.
3. Exécutez la commande :

```text
Dev Containers: Rebuild and Reopen in Container
```

Le Dev Container s’appuie sur la même configuration Docker Compose que le démarrage Docker classique.

Une fois le conteneur ouvert, démarrez l’application depuis le terminal intégré :

```bash
./mvnw spring-boot:run
```

### Autres IDE

Le projet reste indépendant de l’éditeur utilisé.

Vous pouvez utiliser IntelliJ IDEA, Eclipse ou tout autre IDE, à condition de disposer de Docker. L’environnement peut être lancé avec :

```bash
docker compose -f .devcontainer/compose.yaml up --build
```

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
