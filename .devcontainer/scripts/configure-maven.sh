#!/bin/sh

set -eu

MAVEN_DIRECTORY="/root/.m2"
MAVEN_SETTINGS_FILE="${MAVEN_DIRECTORY}/settings.xml"

mkdir -p "${MAVEN_DIRECTORY}"

cp \
    /workspace/.devcontainer/settings.xml \
    "${MAVEN_SETTINGS_FILE}"

chmod 600 "${MAVEN_SETTINGS_FILE}"

echo "Maven settings configured in ${MAVEN_SETTINGS_FILE}"