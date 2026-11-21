# SHAPEZ

Projet Java réalisé dans le cadre du TP de conception logicielle. Il modélise les
éléments principaux d'un système de convoyage de formes sur une grille.

## Fonctionnalités

Le projet contient actuellement les éléments suivants :

- création d'une `Forme` identifiée par un entier ;
- création d'une `Cellule` positionnée par ses coordonnées `(x, y)` ;
- vérification de l'état libre ou occupé d'une cellule ;
- association d'une machine à une cellule ;
- orientation d'une cellule selon les points cardinaux `NORD`, `SUD`, `EST` et
  `OUEST` ;
- création d'un `Tapis` avec une entrée et une sortie orientées ;
- stockage temporaire et déplacement de formes dans la hiérarchie des
  convoyeurs ;
- gestion des convoyeurs ajoutés à une `Grille` ;
- mise à jour des transferts de formes et conservation du nombre de formes ;
- tests unitaires de construction ;
- tests des mouvements et de la disponibilité des convoyeurs ;
- tests de la grille, des destinations et de la conservation des formes.

## Spécifications

Le modèle objet est organisé autour des classes suivantes :

- `Machine` : classe mère des machines installées sur la grille ;
- `Convoyeur` : classe abstraite représentant le déplacement et le stockage
  d'une forme ;
- `Tapis` : convoyeur installé sur une cellule, avec une direction d'entrée et
  une direction de sortie ;
- `Cellule` : emplacement de la grille contenant ses coordonnées et, le cas
  échéant, une machine ;
- `CelluleOriente` : couple formé par une cellule et une direction ;
- `Forme` : objet transporté par les convoyeurs ;
- `Cardinal` : énumération des quatre directions possibles ;
- `Grille` : ensemble des cellules et convoyeurs mis à jour ensemble.

Un tapis ne peut être créé que sur une cellule libre. Sa création associe
automatiquement le tapis à cette cellule. Une forme peut être stockée, chargée
sur un convoyeur, puis déplacée vers la machine située à sa sortie.

## Arborescence

```text
shapez/
├── GUIDE_GIT_GITHUB.md
├── Partie 3.pdf
├── README.md
├── ressources/
│   └── q15.graph.png
├── shapez.jar
├── src/
│   ├── Cardinal.java
│   ├── Cellule.java
│   ├── CelluleOriente.java
│   ├── Convoyeur.java
│   ├── Forme.java
│   ├── Grille.java
│   ├── Machine.java
│   ├── Main.java
│   └── Tapis.java
└── tests/
    ├── AllTests.java
    ├── TestCellule.java
    ├── TestCelluleOrientee.java
    ├── TestConvoyeur.java
    ├── TestFirstPart.java
    ├── TestForme.java
    ├── TestGrille.java
    └── TestTapis.java
```

*(Note : le dossier `bin/` est généré automatiquement lors de la compilation).*

## Auteurs / date de dernière modification

- Ghiles Seddiki
- Vincent Brelier
- Gaby Nimuzima
- Marc-Eloi de Besombes
- Zyad Zougaghi Kassimi-Alaoui

Dernière mise à jour du README : 21 novembre 2026.

## Guide d'utilisation

### Prérequis

- Java Development Kit (JDK 17 ou supérieur) ;
- Un terminal ou un IDE (VS Code, IntelliJ, Eclipse).

### Exécution rapide via l'archive JAR

Le projet embarque une archive exécutable `shapez.jar` permettant de lancer directement la simulation ou les tests sans recompiler :

- **Lancer la simulation principale :**
  ```bash
  java -jar shapez.jar
  ```

- **Lancer l'ensemble de la suite de tests :**
  ```bash
  java -cp shapez.jar tests.AllTests
  ```

### Compilation manuelle

Depuis la racine du dossier `shapez/`, la compilation vers le répertoire `bin/` s'effectue avec :

```bash
javac -d bin src/*.java tests/*.java
```

*(Pour régénérer l'archive `.jar` après modification : `jar cfe shapez.jar src.Main -C bin .`)*

### Exécution après compilation manuelle

- **Programme principal (`src.Main`) :**
  ```bash
  java -cp bin src.Main
  ```

- **Lancement de tous les tests en une fois :**
  ```bash
  java -cp bin tests.AllTests
  ```

- **Exécution individuelle des fichiers de test :**
  ```bash
  java -cp bin tests.TestForme
  java -cp bin tests.TestCellule
  java -cp bin tests.TestCelluleOrientee
  java -cp bin tests.TestTapis
  java -cp bin tests.TestConvoyeur
  java -cp bin tests.TestGrille
  java -cp bin tests.TestFirstPart
  ```

Chaque test affiche un message de réussite ou lève une `AssertionError` en cas de comportement incorrect.

## Licence

Aucune licence open source n'est actuellement déclarée pour ce projet.
