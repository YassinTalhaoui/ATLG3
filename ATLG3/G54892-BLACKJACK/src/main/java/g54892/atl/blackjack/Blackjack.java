/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack; 

import g54892.atl.blackjack.controller.Controller;
import g54892.atl.blackjack.controller.MoreThan21Exception;
import g54892.atl.blackjack.model.Deck;
import g54892.atl.blackjack.view.View;

/**
 * This class contains just a main class to play at blackjack.
 *
 * @author Talhaoui Yassin - G54892.-
 */
public class Blackjack {

    public static void main(String[] args) throws MoreThan21Exception {
        Controller controller = new Controller(new Deck(), new View());
        controller.startGame();
    }
}
