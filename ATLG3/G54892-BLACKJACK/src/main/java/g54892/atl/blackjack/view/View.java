/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.view;

import g54892.atl.blackjack.model.Card;
import static g54892.atl.blackjack.view.Color.RED;
import java.util.Scanner;

/**
 * This class regroups every interaction with the user and any view details.
 *
 * @author Talhaoui Yassin - G54892.
 */
public class View implements InterfaceView {

    private final Scanner kbd = new Scanner(System.in);

    /**
     * Prints a title for the game.
     */
    @Override
    public void displayTitle() {
        System.out.println("                         | --------- |\n"
                + RED + "                         | Blackjack |\n"
                + "                         | --------- |\n");
    }

    /**
     * Asks for the name of the player.
     */
    @Override
    public String askName() {
        System.out.println("Please enter your name : ");
        String name = kbd.nextLine();
        System.out.println("Hello " + name + " !" + " Let's play blackjack\n");
        return name;
    }

    /**
     * Ask the player if he wants one more card.
     *
     * @return the answer of the player
     */
    @Override
    public String askOtherCard() {
        System.out.println("Do you want another card ? (Please enter yes or no)");
        String answer = kbd.nextLine();
        System.out.print("\n");
        return answer;
    }

    /**
     * Initializes the game by dealing the player 2 first cards.
     *
     * @param first Card the fisrt card that the user will receive.
     * @param second Card the second received card
     */
    @Override
    public void initGame(Card first, Card second) {
        System.out.println("You will begin with these two cards :\n");
        System.out.println("First card : " + first);
        System.out.println("Second Card : " + second);
    }

    /**
     * Displays the card obtained each time a card is drawn.
     *
     * @param hit Card, the obtained card.
     */
    @Override
    public void hitCard(Card hit) {
        System.out.println("Obtained card : " + hit);
    }

    /**
     * Announces that it is the bank's turn and gives its strategy.
     */
    @Override
    public void bankPlay() {
        System.out.println("So, it's the bank's turn");
        System.out.println("The bank plays until at least 17 points are scored.");
        System.out.println("");
    }

    /**
     * Displays the current score of the player.
     *
     * @param score Integer, the score of the player.
     */
    @Override
    public void displayScore(int score) {
        System.out.println("You current Score : " + score + "\n");
    }

    /**
     * Displays the score of the bank.
     *
     * @param score Integer, the score of the bank.
     */
    @Override
    public void diplayBankScore(int score) {
        System.out.println("The score of the bank : " + score);
    }

    /**
     * Announces to the player that he has won.
     *
     * @param name String, the name of the player.
     */
    public void win(String name) {
        System.out.println("=================================");
        System.out.println(RED + "Congratulations, " + name + " you won.");
        System.out.println("=================================");
    }

    /**
     * Announcement to the player that he has lost.
     *
     * @param name String, the name of the player.
     */
    @Override
    public void lose(String name) {
        System.out.println("=======================");
        System.out.println(RED + "Sorry, " + name + " you lose.");
        System.out.println("=======================");
    }

    /**
     * Announces that the player and the bank have obtained an equal score.
     */
    @Override
    public void equalScore() {
        System.out.println("================================================");
        System.out.println("The banks and you have obtained an equal score !");
        System.out.println("================================================");

    }
}
