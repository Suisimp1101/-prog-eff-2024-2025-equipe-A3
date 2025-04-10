#!/bin/bash

# Création d'un dossier et compilation des fichiers java (pour ne pas mélanger les fichiers .class)
mkdir -p bin
javac -d bin src/Main.java
cd bin

# Couleurs
WHITE='\033[0m'
RED='\033[0;31m'
GREEN='\033[0;32m'
CYAN='\033[1;36m'

declare -i NB_TEST=0
declare -i TEST_REUSSI=0

# Exécution du programme avec les fichiers .in de test
for InFiles in ../sample/*.in
do
    FILEREF=${InFiles%.*} #../sample/sampleXX
    FILENAME=${FILEREF#../sample/} #sampleXX
    NB_TEST+=1
    echo -e "Test actuel : ${CYAN}$FILENAME${WHITE}"
    time java src.Main $InFiles >| $FILENAME.out # Exécution du programme sur un fichier .in
    diff $FILEREF.ans $FILENAME.out > /dev/null # Comparaison du fichier .out et du fichier .ans (et n'affiche rien)
    # Vérification de la valeur de retour de diff, et affiche la réussite ou non du test en fonction
    if [[ $? == 0 ]]
    then
        echo -e "Le test ${CYAN}$FILENAME${WHITE} est ${GREEN}réussi${WHITE}."
        TEST_REUSSI+=1
    else
        echo -e "Le test ${CYAN}$FILENAME${WHITE} est ${RED}un échec${WHITE}."
    fi
    echo 
done

for InFiles in ../secret/*.in
do
    FILEREF=${InFiles%.*} #../sample/sampleXX
    FILENAME=${FILEREF#../secret/} #sampleXX
    NB_TEST+=1
    echo -e "Test actuel : ${CYAN}$FILENAME${WHITE}"
    time java src.Main $InFiles >| $FILENAME.out # Exécution du programme sur un fichier .in
    diff $FILEREF.ans $FILENAME.out > /dev/null # Comparaison du fichier .out et du fichier .ans (et n'affiche rien)
    # Vérification de la valeur de retour de diff, et affiche la réussite ou non du test en fonction
    if [[ $? == 0 ]]
    then
        echo -e "Le test ${CYAN}$FILENAME${WHITE} est ${GREEN}réussi${WHITE}."
        TEST_REUSSI+=1
    else
        echo -e "Le test ${CYAN}$FILENAME${WHITE} est ${RED}un échec${WHITE}."
    fi
    echo 
done
echo "Tests réussis : $TEST_REUSSI/$NB_TEST"
