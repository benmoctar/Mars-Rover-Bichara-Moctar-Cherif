package fr.univ_amu.m1info;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class GridToroidalTest {

    Grid grid = new GridToroidal(4, 5); // height=4, width=5

    @Test
    void forward_wraps_on_edges() {
        assertThat(grid.forward(new Coordinates(4, 0), Direction.EAST))
                .isEqualTo(new Coordinates(0, 0));
        assertThat(grid.forward(new Coordinates(0, 0), Direction.WEST))
                .isEqualTo(new Coordinates(4, 0));
        assertThat(grid.forward(new Coordinates(0, 3), Direction.NORTH))
                .isEqualTo(new Coordinates(0, 0));
        assertThat(grid.forward(new Coordinates(0, 0), Direction.SOUTH))
                .isEqualTo(new Coordinates(0, 3));
    }

    @Test
    void willExit_isAlwaysFalse() {
        assertThat(grid.willExit(new Coordinates(4, 3), Direction.EAST)).isFalse();
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.WEST)).isFalse();
        assertThat(grid.willExit(new Coordinates(0, 3), Direction.NORTH)).isFalse();
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.SOUTH)).isFalse();
    }
}
