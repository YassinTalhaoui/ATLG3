/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the bank, of our blackjack game that plays against the
 * player.
 *
 * @author Talhoui Yassin - G54892.
 */
public class Bank extends Users {

    /**
     * Constructor of Bank.
     */
    public Bank() {
        super.hand = new ArrayList<>();
        super.score = 0;
    }

    /**
     * Simple getter of score.
     *
     * @return score, the score of the player.
     */
    public int getScore() {
        return super.score;
    }

    /**
     * Simple getter of hand.
     *
     * @return hand, the cards that that the user obtained.
     */
    public List getHand() {
        return super.hand;
    }

    /**
     * Simulates the bank's blackjack strategy: the bank draws an additional
     * card as long as its score is below 17.
     *
     * @param d Deck a given deck.
     */
    public void bankStrategy(Deck d) {
        for (int i = 0; score < 17; i++) {
            super.hit(d);
            System.out.println("The bank obtained :");
            System.out.println(super.hand.get(i));
        }
    }
}
