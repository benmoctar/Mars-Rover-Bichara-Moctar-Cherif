package fr.univ_amu.m1info;

import fr.univ_amu.m1info.input.GridConfiguration;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.input.RoverConfiguration;
import fr.univ_amu.m1info.output.MarsRoverOutput;
import fr.univ_amu.m1info.simulator.Simulator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class SimulatorTest {

    @Test
    void rectangular_rover_destroyed_when_exiting() {
        GridConfiguration grid = new GridConfiguration(2, 2, GridKind.RECTANGULAR, List.of());
        Position start = new Position(new Coordinates(0, 0), Direction.SOUTH); // va sortir
        RoverConfiguration rc = new RoverConfiguration(start, List.of(Command.MOVE));
        MarsRoverInput input = new MarsRoverInput(grid, List.of(rc));

        MarsRoverOutput out = new Simulator().run(input);

        assertThat(out.finalRoverStates()).hasSize(1);
        assertThat(out.finalRoverStates().get(0).isDestroyed()).isTrue();
        // position finale = avant la sortie (reste 0,0 SOUTH)
        assertThat(out.finalRoverStates().get(0).position())
                .isEqualTo(new Position(new Coordinates(0, 0), Direction.SOUTH));
    }

    @Test
    void toroidal_rover_wraps_not_destroyed() {
        GridConfiguration grid = new GridConfiguration(2, 2, GridKind.TOROIDAL, List.of());
        Position start = new Position(new Coordinates(0, 0), Direction.WEST);
        RoverConfiguration rc = new RoverConfiguration(start, List.of(Command.MOVE));
        MarsRoverInput input = new MarsRoverInput(grid, List.of(rc));

        MarsRoverOutput out = new Simulator().run(input);

        assertThat(out.finalRoverStates()).hasSize(1);
        assertThat(out.finalRoverStates().get(0).isDestroyed()).isFalse();
        assertThat(out.finalRoverStates().get(0).position())
                .isEqualTo(new Position(new Coordinates(1, 0), Direction.WEST)); // wrap 0->1 (width=2)
    }
}
