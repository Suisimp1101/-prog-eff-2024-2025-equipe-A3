#!/bin/bash

# Création d'un dossier et compilation des fichiers java (pour ne pas mélanger les fichiers .class)
mkdir -p bin
javac -d bin src/Main.java
cd bin

# Couleurs
OG='\033[0m'
RED='\033[0;31m'
GREEN='\033[0;32m'
CYAN='\033[1;36m'

# Exécution du programme avec les fichiers .in de test
for InFiles in ../sample/*.in
do
    FILEREF=${InFiles%.*}
    FILENAME=${FILEREF#../sample/}
    echo -e "Test actuel : ${CYAN}$FILENAME${OG}"
    java src.Main $InFiles # Exécution du programme sur un fichier .in
    diff $FILEREF.ans $FILEREF.out > /dev/null # Comparaison du fichier .out et du fichier .ans (et n'affiche rien)
    # Vérification de la valeur de retour de diff, et affiche la réussite ou non du test en fonction
    if [[ $? == 0 ]]
    then
        echo -e "Le test ${CYAN}$FILENAME${OG} est ${GREEN}réussi${OG}."
    else
        echo -e "Le test ${CYAN}$FILENAME${OG} est ${RED}un échec${OG}."
    fi
    echo
done
