#!/usr/bin/env bash
cd "$(dirname "$0")"
mkdir -p out
javac --add-modules jdk.httpserver -d out src/Main.java || exit 1
java --add-modules jdk.httpserver -cp out Main
