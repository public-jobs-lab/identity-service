FROM maven:3.9.11-eclipse-temurin-25

ARG GRPCURL_VERSION=1.9.3

WORKDIR /workspace

RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        curl \
        jq \
    && ARCH="$(dpkg --print-architecture)" \
    && case "${ARCH}" in \
        amd64) GRPCURL_ARCH="x86_64" ;; \
        arm64) GRPCURL_ARCH="arm64" ;; \
        *) echo "Architecture non supportée : ${ARCH}" && exit 1 ;; \
    esac \
    && curl -fsSL "https://github.com/fullstorydev/grpcurl/releases/download/v${GRPCURL_VERSION}/grpcurl_${GRPCURL_VERSION}_linux_${GRPCURL_ARCH}.tar.gz" \
        | tar -xz -C /usr/local/bin grpcurl \
    && chmod +x /usr/local/bin/grpcurl \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*