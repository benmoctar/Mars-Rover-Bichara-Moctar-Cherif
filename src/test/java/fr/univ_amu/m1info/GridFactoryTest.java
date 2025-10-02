package fr.univ_amu.m1info;

import fr.univ_amu.m1info.simulator.GridFactory;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class GridFactoryTest {

    @Test
    void create_rectangular_returnsGridRectangular() {
        Grid grid = GridFactory.create(4, 5, GridKind.RECTANGULAR);
        assertThat(grid).isInstanceOf(GridRectangular.class);
        assertThat(grid.getHeight()).isEqualTo(4);
        assertThat(grid.getWidth()).isEqualTo(5);
    }

    @Test
    void create_toroidal_returnsGridToroidal() {
        Grid grid = GridFactory.create(3, 7, GridKind.TOROIDAL);
        assertThat(grid).isInstanceOf(GridToroidal.class);
        assertThat(grid.getHeight()).isEqualTo(3);
        assertThat(grid.getWidth()).isEqualTo(7);
    }

    @Test
    void create_spherical_throwsUnsupportedOperation() {
        assertThatThrownBy(() -> GridFactory.create(2, 2, GridKind.SPHERICAL))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
