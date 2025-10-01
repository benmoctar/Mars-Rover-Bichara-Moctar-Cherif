package fr.univ_amu.m1info;


import java.util.List;

public record MarsRoverOutput(String percentageExplored, List<MarsRoverState> finalRoverStates) { }
