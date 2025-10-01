package fr.univ_amu.m1info.input;
import fr.univ_amu.m1info.Coordinates;
import fr.univ_amu.m1info.GridKind;

import java.util.List;

public record GridConfiguration(int width, int height, GridKind kind,
                                List<Coordinates> obstacleCoordinates) {
}
