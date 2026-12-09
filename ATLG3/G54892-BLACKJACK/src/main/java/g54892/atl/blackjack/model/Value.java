/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

/**
 * Enumeration of the traditional values of a 52 cards game.
 *
 * @author Talhoui Yassin - G54892.
 */
public enum Value {
    ACE("As", 1),
    TWO("Deux", 2),
    THREE("Trois", 3),
    FOUR("Quatre", 4),
    FIVE("Cinq", 5),
    SIX("Six", 6),
    SEVEN("Sept", 7),
    EIGHT("Huit", 8),
    NINE("Neuf", 9),
    TEN("Dix", 10),
    JACK("Valet", 10),
    QUEEN("Dame", 10),
    KING("Rois", 10);
    private final String str;
    private int point;

    /**
     * Constructor of Value.
     *
     * @param str a given String, a french translation of each value.
     */
    private Value(String str, int point) {
        this.str = str;
        this.point = point;
    }

    /**
     * Simple getter of point.
     *
     * @return value, the point of the card.
     */
    public int getPoint() {
        return point;
    }

    /**
     * Simple setter of point
     *
     * @param point, an Integer the new point of the card.
     */
    public void setPoint(int point) {
        this.point = point;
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
