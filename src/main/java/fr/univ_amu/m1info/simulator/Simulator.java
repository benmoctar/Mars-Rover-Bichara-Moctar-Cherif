package fr.univ_amu.m1info.simulator;

import fr.univ_amu.m1info.*;
import fr.univ_amu.m1info.input.*;
import fr.univ_amu.m1info.output.*;

import java.util.*;

public final class Simulator {

    public MarsRoverOutput run(MarsRoverInput input) {
        Grid grid = GridFactory.create(input.grid().height(), input.grid().width(), input.grid().kind());

        Set<Coordinates> explored = new HashSet<>();
        List<MarsRoverState> states = new ArrayList<>();

        for (RoverConfiguration rc : input.rovers()) {
            Position cur = rc.position();
            boolean destroyed = false;

            // départ exploré
            explored.add(cur.coordinates());

            for (Command cmd : rc.commands()) {
                switch (cmd) {
                    case LEFT  -> cur = new Position(cur.coordinates(), cur.orientation().left());
                    case RIGHT -> cur = new Position(cur.coordinates(), cur.orientation().right());
                    case MOVE  -> {
                        if (grid.willExit(cur.coordinates(), cur.orientation())) {
                            destroyed = true;
                            // on arrête d'exécuter les commandes restantes
                            rc.commands().subList(rc.commands().indexOf(cmd), rc.commands().size()).clear();
                        } else {
                            Coordinates next = grid.forward(cur.coordinates(), cur.orientation());
                            cur = new Position(next, cur.orientation());
                            explored.add(next);
                        }
                    }
                }
                if (destroyed) break;
            }

            states.add(new MarsRoverState(destroyed, cur));
        }

        int totalCells = grid.getWidth() * grid.getHeight();
        int percent = (int) Math.round((explored.size() * 100.0) / totalCells);
        String percentageExplored = percent + " %";

        return new MarsRoverOutput(percentageExplored, states);
    }
}
