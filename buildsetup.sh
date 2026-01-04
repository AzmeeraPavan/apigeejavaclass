#!/bin/bash
# -*- mode:shell-script; coding:utf-8; -*-

echo
echo "This script downloads Apigee JAR files and installs them into the local Maven repo."
echo

# ---------------- message-flow ----------------
curl -L -o message-flow-1.0.0.jar \
https://us-maven.pkg.dev/apigee-release/apigee-java-callout-dependencies/com/apigee/gateway/libraries/message-flow/1.0.0/message-flow-1.0.0.jar

mvn install:install-file \
  -Dfile=$(pwd)/message-flow-1.0.0.jar \
  -DgroupId=com.apigee.gateway.libraries \
  -DartifactId=message-flow \
  -Dversion=1.0.0 \
  -Dpackaging=jar \
  -DgeneratePom=true

rm message-flow-1.0.0.jar

# ---------------- expressions ----------------
curl -L -o expressions-1.0.0.jar \
https://us-maven.pkg.dev/apigee-release/apigee-java-callout-dependencies/com/apigee/infra/libraries/expressions/1.0.0/expressions-1.0.0.jar

mvn install:install-file \
  -Dfile=$(pwd)/expressions-1.0.0.jar \
  -DgroupId=com.apigee.infra.libraries \
  -DartifactId=expressions \
  -Dversion=1.0.0 \
  -Dpackaging=jar \
  -DgeneratePom=true

rm expressions-1.0.0.jar

echo
echo "done."
echo