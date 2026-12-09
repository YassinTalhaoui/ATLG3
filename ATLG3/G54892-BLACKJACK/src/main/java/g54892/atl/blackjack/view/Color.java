/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.view;
 
/**
 * Enum of colors.
 *
 * @author Talhaoui Yassin - G54892.
 */
public enum Color {
    RED("\033[31;38m"),
    GREEN("\033[32;38m"),
    BLUE("\033[34;38m");

    private final String code;

    /**
     * Constructor of Color.
     *
     * @param code a given String that represents an escape code.
     */
    private Color(String code) {
        this.code = code;
    }

    /**
     * Returns the given string in color
     *
     * @param text a given String.
     * @return the colored String
     */
    public String color(String text) {
        return code + text + "\033[m";
    }

    /**
     * This object (which is already a string!) is itself returned.
     *
     * @return the string itself.
     */
    @Override
    public String toString() {
        return this.code;
    }
}
