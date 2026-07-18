#!/bin/sh

set -eu

MAVEN_DIRECTORY="/root/.m2"
MAVEN_SETTINGS_FILE="${MAVEN_DIRECTORY}/settings.xml"

mkdir -p "${MAVEN_DIRECTORY}"

cat > "${MAVEN_SETTINGS_FILE}" <<'EOF'
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 https://maven.apache.org/xsd/settings-1.0.0.xsd">

    <servers>
        <server>
            <id>github</id>
            <username>${env.GITHUB_USERNAME}</username>
            <password>${env.GITHUB_TOKEN}</password>
        </server>
    </servers>

</settings>
EOF

chmod 600 "${MAVEN_SETTINGS_FILE}"

echo "Maven settings configured in ${MAVEN_SETTINGS_FILE}"