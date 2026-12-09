/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

import static g54892.atl.blackjack.view.Color.RED;

/**
 * This class represents each card of the deck.
 *
 * @author Talhaoui Yassin - G54892.
 */
public class Card {

    private Color color;
    private Value value;

    /**
     * Constructor of Card.
     *
     * @param color the color of the card (enumeration).
     * @param value the value of the card (enumeration).
     */
    public Card(Color color, Value value) {
        if (color == null || value == null) {
            throw new IllegalArgumentException("Illegal Argument !!!");
        }
        this.color = color;
        this.value = value;
    }

    /**
     * Simple getter of color.
     *
     * @return the color of the card.
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Simple getter of getValue.
     *
     * @return the value of the card.
     */
    public Value getValue() {
        return this.value;
    }

    /**
     * This object (which is already a string!) is itself returned.
     *
     * @return the string itself.
     */
    @Override
    public String toString() {
        return this.value.toString() + " de " + this.color.toString() + RED + "\n";
    }
}
