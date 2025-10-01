package fr.univ_amu.m1info.output;


import java.util.List;

public record MarsRoverOutput(String percentageExplored, List<MarsRoverState> finalRoverStates) { }
