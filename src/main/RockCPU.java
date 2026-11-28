package main;

public class RockCPU extends GameCPU {
    public RockCPU(String name) {
        super(name);
    }
    
    public String makeChoice(int choiceRangeNum) {
        if (choiceRangeNum <= rockIndex + weight) {
            return "rock";
        } else if (choiceRangeNum <= paperIndex + weight) {
            return "paper";
        }
        return "scissor";
    }
}
