/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package esi.atl.g54892.cards;

/**
 * This class contains a main methode that which creates a deck of cards,
 * shuffles it, and draws and displays the first n cards.
 *
 * @author Talhaoui Yassin - G54892.
 */
public class Main {

    /**
     * To execute this main method you have to run the project not this class.
     *
     * @param args Array of given line arguments.
     */ 
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();
        try {
            int n = Integer.parseInt(args[0]);
            if (n > deck.size() || n < 0) {
                throw new IllegalArgumentException("Illegal argument !!!");
            }
            for (int i = 1; i <= n; i++) {
                System.out.println("Random card " + i + " : " + deck.hit());
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e);
        }
    }
}
