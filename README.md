# Mars Rover — TP

## 1) Objectif
Simuler le déplacement de rovers sur une grille **RECTANGULAR** (bords destructifs) ou **TOROIDAL** (wrap), à partir d’un **YAML d’entrée**, puis produire un **YAML de sortie** contenant :
- le **pourcentage exploré** (cases uniques visitées, départs inclus) ;
- l’**état final** de chaque rover (`isDestroyed`, `position`).

---

## 2) Architecture (code propre + SOLID)

```
src/
 └─ main/
     ├─ java/
     │   └─ fr/univ_amu/m1info/
     │       ├─ Main.java                 # point d’entrée : coordonne lire → simuler → écrire
     │       ├─ io/
     │       │   └─ YamlIO.java           # lecture/écriture YAML (Jackson)
     │       ├─ simulator/
     │       │   ├─ Simulator.java        # logique d’exécution (métier)
     │       │   └─ GridFactory.java      # choisit la grille (RECTANGULAR/TOROIDAL)
     │       ├─ input/
     │       │   ├─ MarsRoverInput.java
     │       │   ├─ GridConfiguration.java
     │       │   └─ RoverConfiguration.java
     │       ├─ output/
     │       │   ├─ MarsRoverOutput.java
     │       │   └─ MarsRoverState.java
     │       ├─ Grid.java                 # interface (strategy)
     │       ├─ GridRectangular.java      # bords destructifs (sortie = destruction)
     │       ├─ GridToroidal.java         # wrap modulo (jamais de destruction)
     │       ├─ GridKind.java             # RECTANGULAR | TOROIDAL | (SPHERICAL non impl.)
     │       ├─ Command.java              # LEFT | RIGHT | MOVE
     │       ├─ Direction.java            # NORTH | EAST | SOUTH | WEST (+ left/right)
     │       ├─ Position.java             # record { coordinates, orientation }
     │       └─ Coordinates.java          # record { x, y }
 └─ resources/
     └─ input.yml                         # fichier d’entrée
```

**Rôles clés**
- **Main** : coordonne (pas de logique métier ni I/O bas niveau).
- **YamlIO** : lecture/écriture YAML (SRP).
- **Simulator** : applique les commandes, gère destruction/wrap, calcule l’exploration.
- **Grid + GridRectangular/GridToroidal** : Strategy pour la règle de déplacement.
- **GridFactory** : centralise la création de la grille.

---

## 3) Prérequis
- Java 21 (ou compatible)
- Gradle
- Dépendance : `com.fasterxml.jackson.dataformat:jackson-dataformat-yaml`

`build.gradle.kts` (extrait) :
```kotlin
plugins {
    id("java")
    id("application")
}
application {
    mainClass.set("fr.univ_amu.m1info.Main")
}
dependencies {
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.20.0")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
tasks.test { useJUnitPlatform() }
```

---

## 4) Lancer le projet

### A) Avec `src/main/resources/input.yml`
```bash
./gradlew run
```

### B) Avec un autre fichier d’entrée
```bash
./gradlew run --args="chemin/vers/mon_input.yml"
```

### Fichier de sortie
- Recommandé (propre) : `build/output.yml`
- Variante simple : `output.yml` à la racine (changer une seule ligne dans `Main`)

---

## 5) Format YAML d’entrée (exemple)

```yaml
grid:
  width: 5
  height: 5
  kind: RECTANGULAR
  obstacleCoordinates:
    - { x: 3, y: 3 }
    - { x: 4, y: 3 }

rovers:
  - position:
      coordinates: { x: 1, y: 2 }
      orientation: NORTH
    commands: [LEFT, MOVE, LEFT, MOVE, LEFT, MOVE, LEFT, MOVE, MOVE]

  - position:
      coordinates: { x: 3, y: 3 }
      orientation: EAST
    commands: [MOVE, MOVE, RIGHT, MOVE, MOVE, RIGHT, MOVE, RIGHT, RIGHT, MOVE]
```

- `kind` : `RECTANGULAR` (bord destructif) ou `TOROIDAL` (wrap modulo)
- `commands` : liste de `LEFT | RIGHT | MOVE`

---

## 6) Format YAML de sortie (exemple)

```yaml
percentageExplored: "28 %"
finalRoverStates:
  - isDestroyed: false
    position:
      coordinates: { x: 1, y: 3 }
      orientation: NORTH
  - isDestroyed: false
    position:
      coordinates: { x: 4, y: 3 }
      orientation: EAST
```

---

## 7) Notes & choix de conception
- `percentageExplored` est une **chaîne** (ex : `"28 %"`) pour coller à l’exemple du sujet.
- `obstacleCoordinates` est **accepté** dans l’entrée mais **non utilisé** (comportement non spécifié dans cette partie).
- `SPHERICAL` est déclaré dans `GridKind` mais **non implémenté**.

---

## 8) Dépannage rapide
- *input introuvable* : placez `input.yml` dans `src/main/resources` ou utilisez `--args`.
- *enum inconnue* (kind/orientation/commande) : vérifiez l’orthographe (`RECTANGULAR`, `NORTH`, `MOVE`, …).
- *pas d’output* : vérifiez la console ; le chemin absolu de `output.yml` est affiché à la fin.

---

## 9) Pistes d’amélioration (optionnel)
- Gérer réellement `obstacleCoordinates` (bloquer un MOVE vers un obstacle).
- Ajouter `SPHERICAL` si demandé.
- Tests JUnit : rotations, wrap, destruction, intégration `Simulator`.