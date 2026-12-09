/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package esi.atl.g54892.cards;

/**
 * Enumeration of the traditional values of a 52 cards game.
 *
 * @author Talhoui Yassin - G54892.
 */
public enum Value {
    ACE("As"),
    TWO("Deux"),
    THREE("Trois"),
    FOUR("Quatre"),
    FIVE("Cinq"),
    SIX("Six"),
    SEVEN("Sept"),
    EIGHT("Huit"),
    NINE("Neuf"),
    TEN("Dix"),
    JACK("Valet"),
    QUEEN("Dame"),
    KING("Rois");
    private final String str;

    /**
     * Constructor of Value.
     *
     * @param str a given String, a french translation of each value.
     */
    private Value(String str) {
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
