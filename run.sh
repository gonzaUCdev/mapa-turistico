#!/usr/bin/env bash
# Compila y ejecuta la aplicación sin herramientas externas.
set -e
rm -rf out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -Dfile.encoding=UTF-8 -cp out Main
