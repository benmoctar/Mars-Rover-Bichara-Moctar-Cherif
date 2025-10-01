package fr.univ_amu.m1info.simulator;

import fr.univ_amu.m1info.*;

public final class GridFactory {
    private GridFactory() {}

    public static Grid create(int height, int width, GridKind kind) {
        return switch (kind) {
            case RECTANGULAR -> new GridRectangular(height, width);
            case TOROIDAL    -> new GridToroidal(height, width);
            case SPHERICAL   -> throw new UnsupportedOperationException("SPHERICAL non implémenté");
        };
    }
}
