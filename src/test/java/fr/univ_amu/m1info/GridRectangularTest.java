package fr.univ_amu.m1info;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class GridRectangularTest {

    Grid grid = new GridRectangular(4, 5); // height=4, width=5

    @Test
    void forward_doesNotWrap() {
        Coordinates c = new Coordinates(0, 0);
        assertThat(grid.forward(c, Direction.EAST)).isEqualTo(new Coordinates(1, 0));
        assertThat(grid.forward(c, Direction.NORTH)).isEqualTo(new Coordinates(0, 1));
    }

    @Test
    void willExit_true_when_target_outside_bounds() {
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.WEST)).isTrue();
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.SOUTH)).isTrue();
        assertThat(grid.willExit(new Coordinates(4, 3), Direction.EAST)).isTrue();
        assertThat(grid.willExit(new Coordinates(4, 3), Direction.NORTH)).isTrue();
    }

    @Test
    void willExit_false_when_target_inside_bounds() {
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.EAST)).isFalse();
        assertThat(grid.willExit(new Coordinates(0, 0), Direction.NORTH)).isFalse();
    }
}
