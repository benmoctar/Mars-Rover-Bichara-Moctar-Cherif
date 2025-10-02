package fr.univ_amu.m1info;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class DirectionTest {

    @Test
    void left_rotates_counterclockwise() {
        assertThat(Direction.NORTH.left()).isEqualTo(Direction.WEST);
        assertThat(Direction.WEST.left()).isEqualTo(Direction.SOUTH);
        assertThat(Direction.SOUTH.left()).isEqualTo(Direction.EAST);
        assertThat(Direction.EAST.left()).isEqualTo(Direction.NORTH);
    }

    @Test
    void right_rotates_clockwise() {
        assertThat(Direction.NORTH.right()).isEqualTo(Direction.EAST);
        assertThat(Direction.EAST.right()).isEqualTo(Direction.SOUTH);
        assertThat(Direction.SOUTH.right()).isEqualTo(Direction.WEST);
        assertThat(Direction.WEST.right()).isEqualTo(Direction.NORTH);
    }
}
