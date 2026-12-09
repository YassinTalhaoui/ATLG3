/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.controller;
 
import static g54892.atl.blackjack.view.Color.RED;

/**
 * Customized exception created to handle the case where the player gets more
 * than 21 points.
 *
 * @author Talhaoui Yassin - G54892.
 */
public class MoreThan21Exception extends Exception {

    /**
     * Constructor of MoreThan21Exception.
     *
     * @param errorMessage String, a given error message.
     */
    public MoreThan21Exception(String errorMessage) {
        super(errorMessage);
    }

    /**
     * Cheks that the given number is below 21.if the number is below 21,
     * displays an error message and exits the programme.
     *
     * @param nb Integer, a given number.
     */
    public static void e(int nb) {
        try {
            if (nb > 21) {
                throw new MoreThan21Exception("ERROR");
            }
        } catch (MoreThan21Exception e) {
            System.out.println(e);
            System.exit(0);
        }
    }

    /**
     * This object (which is already a string!) is itself returned.
     *
     * @return the string itself.
     */
    @Override
    public String toString() {
        return "Sorry, you obtained more than 21 points " + RED;
    }
}
