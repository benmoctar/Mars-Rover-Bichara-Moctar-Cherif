package fr.univ_amu.m1info;

import fr.univ_amu.m1info.Command;
import fr.univ_amu.m1info.Position;

import java.util.List;

public record RoverConfiguration(Position position, List<Command> commands) { }
