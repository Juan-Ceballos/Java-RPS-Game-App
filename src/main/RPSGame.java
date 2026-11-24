package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

import main.GameCPU.BossCPU;
import main.GameCPU.PaperCPU;
import main.GameCPU.RockCPU;
import main.GameCPU.ScissorCPU;

public class RPSGame {
    final RockCPU rocky  = new RockCPU();
    final ScissorCPU cutter = new ScissorCPU();
    final BossCPU boss = new BossCPU(); 
    final PaperCPU piper = new PaperCPU();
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
        gs.displayGameBoard();
        
    }
}
