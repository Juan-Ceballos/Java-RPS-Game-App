package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class RPSGame {
    final GameCPU rocky = new RockCPU("Rocky");
    final GameCPU cutter = new ScissorCPU("Cutter");
    final GameCPU boss = new BossCPU("Boss"); 
    final GameCPU piper = new PaperCPU("Piper");
    final ArrayList<GameCPU> cpus = new ArrayList<>(List.of(rocky, cutter, piper, boss));
    public static void main(String[] args) {
        // int randomNum = ThreadLocalRandom.current().nextInt(0, 3);
        // System.out.println(randomNum); 
        // Scanner myObj = new Scanner(System.in);
        // System.out.println("Enter Choice");
        // System.out.println("you chose:" + choice);
        // String choice = myObj.nextLine();
        GameState gs = new GameState();
        // GameCPU gc = new GameCPU(){};
        //gs.startGauntletPrompt();
        System.out.println(gs.getOpeningPrompt());
        System.out.println(gs.firstOpponentPrompt());
        //gs.displayGameBoard();
        
    }
}
