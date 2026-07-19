# gRPC

## Présentation

Le microservice expose une API gRPC native destinée aux communications entre microservices.

Les contrats sont définis avec Protobuf dans :

```text
src/main/proto/
```

Le serveur gRPC écoute par défaut sur le port :

```text
9090
```

## Tester le serveur

L'environnement de développement fournit l'outil `grpcurl`.

Lister les services disponibles :

```bash
grpcurl \
  -plaintext \
  -import-path src/main/proto \
  -proto publicjobslab/identity/v1/identity.proto \
  localhost:9090 \
  list
```

Lister les méthodes d'un service :

```bash
grpcurl \
  -plaintext \
  -import-path src/main/proto \
  -proto publicjobslab/identity/v1/identity.proto \
  localhost:9090 \
  list publicjobslab.identity.v1.IdentityService
```

## Reflection

La reflection gRPC n'est pas encore activée.

En attendant, `grpcurl` utilise directement les fichiers `.proto`.

La réflexion pourra être activée ultérieurement afin de faciliter le développement et l'exploration des services.