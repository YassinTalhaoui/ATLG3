/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

/**
 * Enumeration of the traditionnal colors of a 52 cards game.
 *
 * @author Talhaoui Yassin - G54892.
 */
public enum Color {
    CLUB("trefle"), DIAMOND("carreau"), HEART("coeur"), SPADE("pique");
    private final String str;

    /**
     * Constructor of Color;
     *
     * @param str a given String, a french translation of each colour.
     */
    private Color(String str) {
        this.str = str;
    }

    /**
     * This object (which is already a string!) is itself returned.
     *
     * @return the string itself.
     */
    @Override
    public String toString() {
        return this.str;
    }
}
