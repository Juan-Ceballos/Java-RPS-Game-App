package main;

public class PaperCPU extends GameCPU {
    public PaperCPU(String name) {
        super(name);
    }
    public String makeChoice(int choiceRangeNum) {
        if (choiceRangeNum <= rockIndex - weight) {
            return "rock";
        } else if (choiceRangeNum <= paperIndex) {
            return "paper";
        }
        return "scissor";
    }
}
