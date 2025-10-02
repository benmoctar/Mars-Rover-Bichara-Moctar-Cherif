package fr.univ_amu.m1info;

import fr.univ_amu.m1info.input.GridConfiguration;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.input.RoverConfiguration;
import fr.univ_amu.m1info.output.MarsRoverOutput;
import fr.univ_amu.m1info.simulator.Simulator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class SimulatorEdgeCasesTest {

    @Test
    void rectangular_stops_commands_after_destruction() {
        GridConfiguration grid = new GridConfiguration(2, 2, GridKind.RECTANGULAR, List.of());
        Position start = new Position(new Coordinates(0, 0), Direction.SOUTH);
        RoverConfiguration rc = new RoverConfiguration(
                start, List.of(Command.MOVE, Command.MOVE, Command.RIGHT, Command.MOVE)
        );
        MarsRoverInput input = new MarsRoverInput(grid, List.of(rc));

        MarsRoverOutput out = new Simulator().run(input);

        assertThat(out.finalRoverStates()).hasSize(1);
        assertThat(out.finalRoverStates().get(0).isDestroyed()).isTrue();
        assertThat(out.finalRoverStates().get(0).position())
                .isEqualTo(new Position(new Coordinates(0, 0), Direction.SOUTH));
    }

    @Test
    void toroidal_multiple_wraps_never_destroy_and_position_is_consistent() {
        GridConfiguration grid = new GridConfiguration(2, 3, GridKind.TOROIDAL, List.of());
        Position start = new Position(new Coordinates(0, 0), Direction.WEST);
        RoverConfiguration rc = new RoverConfiguration(
                start, List.of(Command.MOVE, Command.MOVE, Command.MOVE, Command.MOVE, Command.MOVE)
        );
        MarsRoverInput input = new MarsRoverInput(grid, List.of(rc));
        MarsRoverOutput out = new Simulator().run(input);

        assertThat(out.finalRoverStates()).hasSize(1);
        assertThat(out.finalRoverStates().get(0).isDestroyed()).isFalse();
        assertThat(out.finalRoverStates().get(0).position())
                .isEqualTo(new Position(new Coordinates(1, 0), Direction.WEST));
    }

    @Test
    void percentageExplored_isStringWithSpacePercent() {
        GridConfiguration grid = new GridConfiguration(2, 2, GridKind.RECTANGULAR, List.of());
        Position start = new Position(new Coordinates(0, 0), Direction.EAST);
        RoverConfiguration rc = new RoverConfiguration(start, List.of(Command.MOVE, Command.MOVE));
        MarsRoverInput input = new MarsRoverInput(grid, List.of(rc));

        MarsRoverOutput out = new Simulator().run(input);

        assertThat(out.percentageExplored()).isEqualTo("50 %");
    }
}
