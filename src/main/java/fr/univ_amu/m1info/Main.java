package fr.univ_amu.m1info;

import fr.univ_amu.m1info.io.YamlIO;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.output.MarsRoverOutput;
import fr.univ_amu.m1info.simulator.Simulator;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        YamlIO yaml = new YamlIO();
        try {
            // 1) Lire l'entrée
            MarsRoverInput input = yaml.readInput(args);

            // 2) Exécuter la simulation (métier)
            Simulator simulator = new Simulator();
            MarsRoverOutput output = simulator.run(input);

            // 3) Écrire la sortie
            File out = new File("output.yml");
            // 2eme Option  : sortie dans le dossier build/
            //File out = new File("build/output.yml");

            yaml.writeOutput(out, output);

            System.out.println("✅ Simulation terminée. Résultat: " + out.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("❌ Échec d'exécution: " + e.getMessage());
            e.printStackTrace();
            // pas de System.exit(...) → pratique pendant le dev
        }
    }
}


