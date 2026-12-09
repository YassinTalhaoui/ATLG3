/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.controller;

import g54892.atl.blackjack.model.Bank;
import g54892.atl.blackjack.model.Deck;
import g54892.atl.blackjack.model.Player;
import g54892.atl.blackjack.view.InterfaceView;

/**
 * Controller of the blackjack game, initialises the users, the deck and starts
 * a game.
 *
 * @author Talhaoui Yassin - G54892.
 */
public class Controller {

    Deck deck;
    InterfaceView view;
    Player p;
    Bank b;

    /**
     * Constructor of Controller.
     *
     * @param deck Deck, a given deck.
     * @param view View, a given view.
     */
    public Controller(Deck deck, InterfaceView view) {
        this.deck = deck;
        this.view = view;
        this.p = new Player();
        this.b = new Bank();
    }

    /**
     * Puts in place all the necessary elements to play and starts the game.
     *
     * @throws MoreThan21Exception
     */
    public void startGame() throws MoreThan21Exception {
        view.displayTitle();
        String name = view.askName();
        deck.shuffle();
        view.initGame(p.playerHit(deck), p.playerHit(deck));
        view.displayScore(p.getScore());
        while (view.askOtherCard().equals("yes")) {
            view.hitCard(p.playerHit(deck));
            view.displayScore(p.getScore());
            MoreThan21Exception.e(p.getScore());
        }
        view.bankPlay();
        b.bankStrategy(deck);
        view.diplayBankScore(b.getScore());
        if ((p.getScore() > b.getScore() || b.getScore() > 21)) {
            view.win(name);
        } else if(p.getScore() == b.getScore()){
            view.equalScore();
        }else{
            view.lose(name);
        } 
    }
}
