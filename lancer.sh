#!/bin/bash
# Compile puis lance l'application (à exécuter depuis le dossier du projet).

# Dossier contenant les fichiers .jar de JavaFX
FX=/usr/local/sqldeveloper-24.3.1/sqldeveloper/modules/javafx/linux-x64/lib

# Copie la feuille de style dans bin pour que JavaFX la trouve au lancement
mkdir -p bin && cp src/style.css bin/ &&
javac -encoding UTF-8 --module-path $FX --add-modules javafx.controls -d bin -sourcepath src src/fr/camara/gestiontaches/vue/FenetrePrincipale.java &&
java --module-path $FX --add-modules javafx.controls --enable-native-access=javafx.graphics -cp bin fr.camara.gestiontaches.vue.FenetrePrincipale
