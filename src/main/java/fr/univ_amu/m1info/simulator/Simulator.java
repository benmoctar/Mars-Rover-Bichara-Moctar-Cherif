package fr.univ_amu.m1info.simulator;


import fr.univ_amu.m1info.*;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.input.RoverConfiguration;
import fr.univ_amu.m1info.output.MarsRoverOutput;
import fr.univ_amu.m1info.output.MarsRoverState;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class Simulator {

    public MarsRoverOutput run(MarsRoverInput input) {
        Grid grid = GridFactory.create(input.grid().height(), input.grid().width(), input.grid().kind());

        Set<Coordinates> explored = new HashSet<>();
        List<MarsRoverState> finalStates = new ArrayList<>();

        for (RoverConfiguration rc : input.rovers()) {
            Position cur = rc.position();
            boolean destroyed = false;

            explored.add(cur.coordinates()); // départ exploré

            //  Ne JAMAIS modifier rc.commands() (peut être immuable)
            for (Command cmd : rc.commands()) {
                if (destroyed) break;

                switch (cmd) {
                    case LEFT -> cur = new Position(cur.coordinates(), cur.orientation().left());
                    case RIGHT -> cur = new Position(cur.coordinates(), cur.orientation().right());
                    case MOVE -> {
                        if (grid.willExit(cur.coordinates(), cur.orientation())) {
                            destroyed = true;   // stop exécution pour ce rover
                            break;
                        }
                        Coordinates next = grid.forward(cur.coordinates(), cur.orientation());
                        cur = new Position(next, cur.orientation());
                        explored.add(next);
                    }
                }
            }

            finalStates.add(new MarsRoverState(destroyed, cur));
        }

        int totalCells = grid.getWidth() * grid.getHeight();
        int percent = (int) Math.round((explored.size() * 100.0) / Math.max(1, totalCells));
        String percentageExplored = percent + " %";

        return new MarsRoverOutput(percentageExplored, finalStates);
    }
}
