#!/bin/bash
# Script de compilation du projet Supermarket Manager

echo "=============================================="
echo "  SUPERMARKET MANAGER - Compilation"
echo "=============================================="

SRC="src"
BIN="bin"
MAIN="main.Application"

# Créer le dossier bin
mkdir -p "$BIN"

echo ""
echo ">> Compilation de tous les fichiers Java..."
echo ""

# Compiler tous les fichiers Java en une seule commande
find "$SRC" -name "*.java" | sort > sources.txt
cat sources.txt

javac -encoding UTF-8 -d "$BIN" -sourcepath "$SRC" @sources.txt 2>&1

if [ $? -eq 0 ]; then
    echo ""
    echo "=============================================="
    echo "  COMPILATION RÉUSSIE !"
    echo "=============================================="
    echo ""
    echo ">> Pour lancer l'application :"
    echo "   java -cp bin main.Application"
    echo ""
    rm -f sources.txt
else
    echo ""
    echo "=============================================="
    echo "  ERREURS DE COMPILATION - voir ci-dessus"
    echo "=============================================="
    rm -f sources.txt
    exit 1
fi
