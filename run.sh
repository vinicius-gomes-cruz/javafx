#!/bin/bash

JAVA_FX_LIB="/home/aluno/Downloads/openjfx-21.0.8_linux-x64_bin-sdk/javafx-sdk-21.0.8/lib"

# Compilar
javac --module-path $JAVA_FX_LIB --add-modules javafx.controls -d out src/aulaStageScene/AulaStageScene.java

# Executar
java --module-path $JAVA_FX_LIB --add-modules javafx.controls -cp out aulaStageScene.AulaStageScene
