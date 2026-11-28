package main;

public class ScissorCPU extends GameCPU {
    public ScissorCPU(String name) {
        super(name);
    }
    public String makeChoice(int choiceRangeNum) {
        if (choiceRangeNum <= rockIndex) {
            return "rock";
        } else if (choiceRangeNum <= paperIndex - weight) {
            return "paper";
        }
        return "scissor";
    }
}
