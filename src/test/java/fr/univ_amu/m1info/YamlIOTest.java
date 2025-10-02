package fr.univ_amu.m1info;

import fr.univ_amu.m1info.io.YamlIO;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.output.MarsRoverOutput;
import fr.univ_amu.m1info.output.MarsRoverState;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class YamlIOTest {

    @Test
    void readInput_fromArgs_readsValidYaml() throws Exception {
        // YAML minimal de test
        String yaml = """
            grid:
              width: 2
              height: 2
              kind: RECTANGULAR
            rovers:
              - position:
                  coordinates: { x: 0, y: 0 }
                  orientation: NORTH
                commands: [MOVE]
            """;

        Path tmp = Files.createTempFile("input-", ".yml");
        Files.writeString(tmp, yaml);

        MarsRoverInput input = new YamlIO().readInput(new String[]{ tmp.toString() });

        assertThat(input.grid().width()).isEqualTo(2);
        assertThat(input.grid().height()).isEqualTo(2);
        assertThat(input.rovers()).hasSize(1);

        Files.deleteIfExists(tmp);
    }

    @Test
    void writeOutput_writesYamlFile() throws Exception {
        MarsRoverState state = new MarsRoverState(
                false,
                new Position(new Coordinates(1, 3), Direction.NORTH)
        );
        MarsRoverOutput out = new MarsRoverOutput("28 %", List.of(state));

        Path tmp = Files.createTempFile("output-", ".yml");
        new YamlIO().writeOutput(tmp.toFile(), out);

        String text = Files.readString(tmp);

        // Accepte avec OU sans guillemets selon la config MINIMIZE_QUOTES
        assertThat(text).containsPattern("percentageExplored:\\s*\"?28 %\"?");
        assertThat(text).containsPattern("orientation:\\s*\"?NORTH\"?");

        Files.deleteIfExists(tmp);
    }
}
