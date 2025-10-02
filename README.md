# Mars Rover — TP

## Membre du projet
Bichara Moctar Cherif Ambadi

## Description des emprunts 
## Description
Le code lit un fichier "YAML d’entrée" (grille + rovers), simule l’exécution des commandes et écrit un "YAML de sortie" :
- "percentageExplored" : pourcentage de cases uniques visitées (départs inclus).
- "finalRoverStates" : "isDestroyed" et position finale (coordonnées + orientation) de chaque rover.

Types de grilles :
- "RECTANGULAR" : sortir des bornes détruit le rover (les commandes restantes sont ignorées).
- "TOROIDAL" : les bords bouclent (wrap), pas de destruction pour sortie.

Commandes : 'LEFT', 'RIGHT', 'MOVE'. // Dans notre cas c'est une liste de commandes

Dans input.yml si on veut voir comportement du rover dans une grille Toroidal il suffit juste de remplacer RECTANGULAR par TOROIDAL
## Pré-requis
- Java 21
- Gradle Wrapper (fourni)

## Arborescence utile
- 'src/main/resources/input.yml' : fichier d’entrée unique (par défaut).
- 'build/output.yml' : fichier de sortie généré.

## Build
```bash
./gradlew clean build

## Run 
./gradlew run


## Pour lancer le test JUnit dans gradle
./gradlew test

## Exécuter une classe de test précise telque ici celui de la class SimulatorTest
./gradlew test --tests "fr.univ_amu.m1info.SimulatorTest"


## Test avec rapport de couverture (JaCoCo)
./gradlew test jacocoTestReport
# Ouvrir le rapport HTML via le terminal de git  :
xdg-open build/reports/jacoco/test/html/index.html 

## Documentation utilisé 
Documentation Java SE, supports de cours, “Design Patterns” (GoF), documentation Jackson YAML, JUnit 5 et AssertJ.

## Ressources

Gradle
  - Guide utilisateur (Getting Started) : https://docs.gradle.org/current/userguide/userguide.html
  - DSL Kotlin (référence) : https://docs.gradle.org/current/kotlin-dsl/

JaCoCo & Gradle
  - Plugin Gradle JaCoCo : https://docs.gradle.org/current/userguide/jacoco_plugin.html
  - JaCoCo (site officiel) : https://www.jacoco.org/jacoco/
  - FAQ / Concepts JaCoCo : https://www.jacoco.org/jacoco/trunk/doc/

JUnit 5
  - User Guide : https://junit.org/junit5/docs/current/user-guide/
  - API JUnit Jupiter : https://junit.org/junit5/docs/current/api/

AssertJ
  - Guide & API : https://assertj.github.io/doc/
