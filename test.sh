#!/usr/bin/env bash
# Compila el proyecto junto con las pruebas y las ejecuta.
set -e
rm -rf out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -cp out PruebasMapa
