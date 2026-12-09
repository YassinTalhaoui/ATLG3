/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package g54892.atl.blackjack.model;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Validation of all the metohds of the model (class Deck).
 *
 * @author Talhaoui Yassin - G54892.
 */
public class DeckTest {

    private Deck deck;

    /**
     * Called method before each test, it creates an instance of deck that is
     * used by each test.
     */
    @Before
    public void setUp() {
        deck = new Deck();
    }

    /**
     * Test for method shuffle().
     */
    @Test
    public void testShuffle() {
        System.out.println("Shuffles the deck.");
        deck.shuffle();
    }

    /**
     * Test for the method isEmpty().
     */
    @Test
    public void testIsEmpty() {
        System.out.println("Is the deck empty ?");
        assertFalse(deck.isEmpty());
    }

    /**
     * Test for the methode hit().
     */
    @Test
    public void testHit() {
        System.out.println("Take the first card of the deck.");
        Card a = new Card(Color.CLUB, Value.ACE);
        Card b = deck.hit();
        assertEquals(a.getColor(), b.getColor());
        assertEquals(a.getValue(), b.getValue());
    }

    /**
     * Test for the method size().
     */
    @Test
    public void testSize() {
        System.out.println("The size of the deck after we take a card.");
        deck.hit();
        assertEquals(deck.size(), 51);
    }
} 
