/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

import static g54892.atl.blackjack.model.Value.ACE;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This class is a generalization of a user that plays at blackjack, it could be
 * the bank, or just a player. Contains different user-specific metohdes.
 *
 * @author Talahoui Yassin - G54892.
 */
public abstract class Users {

    protected List<Card> hand = new ArrayList<>();
    protected int score;

    /**
     * Draws a random card from the given deck and returns it.
     *
     * @param d Deck, a given deck.
     * @return the obtained card.
     */
    protected Card hit(Deck d) {
        Card drawn = d.hit();
        this.hand.add(drawn);
        asValue(drawn);
        this.score += drawn.getValue().getPoint();
        return drawn;
    }

    /**
     * Cheks that the given card's value is AS, if the it's value is ACE reads
     * the given answer that is given by the player and gives the corresponding
     * point to the obtained ACE.
     *
     * @param c Card, a given card.
     */
    private void asValue(Card c) {
        if (c.getValue().equals(ACE)) {
            if ("yes".equals(this.answer())) {
                c.getValue().setPoint(11);
            }
        }
    }

    /**
     * Reads a given string, and returns it.
     *
     * @return the answer : yes or no.
     */
    private String answer() {
        System.out.println("Do you want to set the ace value to 11 ? "
                + "(Enter yes or no)\n"
                + " if you choose no, its value remains at 1");
        Scanner kbd = new Scanner(System.in);
        return kbd.nextLine();
    }
}
