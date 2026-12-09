/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.view;

import g54892.atl.blackjack.model.Card;

/**
 * Inteface implemented by View.
 *
 * @author Talhaoui Yassin - G54892.
 */
public interface InterfaceView {

    /**
     * Prints a title for the game.
     */
    void displayTitle();

    /**
     * Asks for the name of the player.
     *
     * @return the name of the player.
     */
    String askName();

    /**
     * Ask the player if he wants one more card.
     *
     * @return the answer of the player
     */
    String askOtherCard();

    /**
     * Initializes the game by dealing the player 2 first cards.
     *
     * @param first Card the fisrt card that the user will receive.
     * @param second Card the second received card
     */
    void initGame(Card first, Card second);

    /**
     * Displays the card obtained each time a card is drawn.
     *
     * @param hit Card, the obtained card.
     */
    void hitCard(Card hit);

    /** 
     * Announces that it is the bank's turn and gives its strategy.
     */
    void bankPlay();

    /**
     * Displays the current score of the player.
     *
     * @param score Integer, the score of the player.
     */
    void displayScore(int score);

    /**
     * Displays the score of the bank.
     *
     * @param score Integer, the score of the bank.
     */
    void diplayBankScore(int score);

    /**
     * Announces to the player that he has won.
     *
     * @param name String, the name of the player.
     */
    void win(String name);

    /**
     * Announces to the player that he has lost.
     *
     * @param name String, the name of the player.
     */
    void lose(String name);
    
    /**
     * Announces that the player and the bank have obtained an equal score.
     */
    void equalScore();
}
