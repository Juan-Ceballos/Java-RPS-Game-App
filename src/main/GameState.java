package main;

/**
 * GameState
 */
public class GameState {
    private int playerScore = 0;
    private int cpuScore = 0;
    private final int winningScore = 10;
    private final int initialScore = 0;
    private final int scoredPoint = 1;
    private int roundCount = 0;
    private final int roundFour = 3;
    private int cpuChoice;
    private int playerChoice;
    private final int rock = 0;
    private final int paper = 1;
    private final int scissor = 2;
    private int gauntletRound = 0;
    private boolean isPlayerWinner;
    private boolean isPlayerTie;
    private boolean playerWon = false;
    private boolean cpuWon = false;
    private int highScore; // add with persistance 
    private String startGauntletPrompt = "Welcome to the rock, paper, scissor gauntlet, you will face four opponents. It's first to ten! Loose to one opponent and you start all over!";
    private String firstOpponentPrompt = "You're first opponent is Rocky Go!";
    private String opponentPrompt = "Your oppenent is ";
    private String winningPrompt = "The winner is: ";
    private String tiePrompt = "Tie!";
    private String cpuPlayerRocky;
    private String cpuPlayerPipper;
    private String cpuPlayerCutter;
    private String cpuPlayerBoss;
    private String currentOpponent;

    public GameState() {}

    public String getOpeningPrompt() {
        return startGauntletPrompt;
    }

    public String firstOpponentPrompt() {
        return firstOpponentPrompt;
    }


    private void increasePlayerScore() {
        playerScore += scoredPoint;
    }

    private void increaseCPUScore() {
        cpuScore += scoredPoint;
    }

    private int getPlayerScore() {
        return playerScore;
    }

    private int getCPUScore() {
        return cpuScore;
    }

    public void displayGameBoard(String roundOpponent) {
        System.out.println(roundOpponent + ": " + getCPUScore());
        System.out.println("You: " + getPlayerScore());
    }

    private void resetScore() { // might be reset whole game most likely
        playerScore = initialScore;
        cpuScore = initialScore;
    }

    private void setCPUChoice(int currentCPUChoice) {
        cpuChoice = currentCPUChoice;
    }

    private void setPlayerChoice(int currentPlayerChoice) {
        playerChoice = currentPlayerChoice;
    }

    private int getCPUChoice() {
        return cpuChoice;
    }

    private int getPlayerChoice() {
        return playerChoice;
    }

    public void checkRock() {
        if (getCPUChoice() == rock) {
            isPlayerTie = true;
        } else if (getCPUChoice() == paper) {
            isPlayerWinner = false;
        } else {
            isPlayerWinner = true;
        }
    }

    public void checkPaper() {
        if (getCPUChoice() == paper) {
            isPlayerTie = true;
        } else if (getCPUChoice() == scissor) {
            isPlayerWinner = false; 
        } else {
            isPlayerWinner = true;
        }
    }

    public void checkScissor() {
        if (getCPUChoice() == scissor) {
            isPlayerTie = true;
        } else if (getCPUChoice() == rock) {
            isPlayerWinner = false;
        } else {
            isPlayerWinner = true;
        }
    }

    public String declareWinnerRound(String cpuName) {
        if (isPlayerWinner) {
            return winningPrompt + "You";
        } else if (isPlayerTie) {
            return tiePrompt;
        } else {
            return winningPrompt + cpuName;
        }
    }

    // public void setOpponent(int round) {
    //     if (round == roundOne) {
    //         currentOpponent = cpuPlayerRocky;
    //     } else if (round == roundTwo) {
    //         currentOpponent = cpuPlayerPipper;
    //     } else if (round == roundThree) {
    //         currentOpponent = cpuPlayerCutter;
    //     } else {
    //         currentOpponent = cpuPlayerBoss;
    //     }
    // }

    public void setWinner() {
        if (getPlayerScore() == 10) {
            playerWon = true;
        } else if (getCPUChoice() == 10) {
            cpuWon = true;
        }
    }


}
