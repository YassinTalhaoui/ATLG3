/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the Player who plays against the bank.
 *
 * @author Talahoui Yassin - G54892.
 */
public class Player extends Users {

    /**
     * Constructor of Player.
     */
    public Player() {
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
    public List<Card> getHand() {
        return super.hand;
    }

    /**
     * Draws a card from the deck and flips it over.
     *
     * @param d Deck, a given deck.
     * @return the card that the player obtained.
     */
    public Card playerHit(Deck d) {
        Card drawn = super.hit(d);
        return drawn;
    }
}
