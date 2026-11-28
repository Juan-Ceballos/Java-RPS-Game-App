package main;

import java.util.ArrayList;

public abstract class GameCPU {
    final int rockIndex = 2;
    final int paperIndex = 5;
    final int scissorIndex = 8;
    final int weight = 1;
    final String rock = "rock";
    final String Paper = "paper";
    final String Scissor = "scissor";
     
    public String myName;

    public GameCPU(String name) {
        myName = name;
    }

    public abstract String makeChoice(int choiceRangeNum); 
}