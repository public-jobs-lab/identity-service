# Protobuf

## Objectif

Les contrats Protobuf définissent l'interface publique du microservice.

Ils constituent le contrat entre :

- les microservices Java (gRPC natif) ;
- le frontend (gRPC-Web) ;
- les clients générés automatiquement.

---

## Arborescence

Les fichiers `.proto` sont organisés par domaine fonctionnel.

```text
src/main/proto/
└── publicjobslab/
    └── identity/
        └── v1/
            └── identity.proto
```

---

## Convention de nommage

Le package Protobuf suit la convention :

```proto
package publicjobslab.identity.v1;
```

Le package Java généré est :

```proto
option java_package = "io.github.publicjobslab.identity.v1";
```

Chaque service expose une responsabilité unique.

Exemple :

```proto
service IdentityService
```

---

## Versionnement

Les évolutions incompatibles doivent créer une nouvelle version du package.

Exemple :

```text
publicjobslab.identity.v1
publicjobslab.identity.v2
```

Les versions existantes ne doivent pas être modifiées de manière incompatible.

---

## Génération du code

Les classes Java sont générées automatiquement lors de la compilation Maven.

Aucun fichier généré ne doit être modifié manuellement.

---

## Philosophie

Les fichiers `.proto` représentent le contrat public du microservice.

Ils doivent rester :

- stables ;
- explicites ;
- indépendants de l'implémentation Java.