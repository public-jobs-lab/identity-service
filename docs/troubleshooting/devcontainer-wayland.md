# Dev Container ne démarre pas sous Windows

## Symptôme

Lors de l'ouverture du projet avec les Dev Containers, le démarrage peut échouer avec une erreur similaire à :

```text
docker: Error response from daemon:
...
wayland-0
...
ubuntu.sock
...
```

## Cause

Ce problème est lié à l'intégration entre :

* Visual Studio Code
* Dev Containers
* Docker Desktop
* WSL
* WSLg (Wayland)

Par défaut, l'extension Dev Containers tente de monter automatiquement le socket Wayland dans le conteneur afin de permettre l'exécution d'applications graphiques Linux.

Le microservice **Identity Service** ne nécessite aucune interface graphique. Ce montage est donc inutile et peut provoquer cette erreur sur certaines configurations Windows.

## Solution

Ouvrir les paramètres utilisateur de Visual Studio Code et ajouter le paramètre suivant :

```json
{
    "dev.containers.mountWaylandSocket": false
}
```

Puis reconstruire le conteneur :

```text
Dev Containers: Rebuild and Reopen in Container
```

## Pourquoi cette solution ?

Le projet exécute uniquement des applications en ligne de commande :

* Java
* Maven
* Spring Boot

Le montage du socket Wayland n'apporte donc aucun bénéfice pour ce projet et peut être désactivé sans impact sur le développement.

## Remarque

Ce paramètre possède une portée **Application** dans Visual Studio Code.

Il ne peut donc pas être versionné dans le dépôt via `.vscode/settings.json` et doit être configuré individuellement par chaque développeur concerné.
