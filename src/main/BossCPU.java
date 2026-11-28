package main;

public class BossCPU extends GameCPU {
    public BossCPU(String name) {
        super(name);
    }
    public String makeChoice(int choiceRangeNum) {
        if (choiceRangeNum <= rockIndex) {
            return "rock";
        } else if (choiceRangeNum <= paperIndex) {
            return "paper";
        }
        return "scissor"; 
    }
}
