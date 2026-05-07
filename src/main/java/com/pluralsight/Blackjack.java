package com.pluralsight;

import java.util.Scanner;

public class Blackjack {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter Player 1's Name: ");
        String p1 = sc.nextLine();

        System.out.print("Enter Player 2's Name: ");
        String p2 = sc.nextLine();

        Deck deck = new Deck();
        deck.shuffle(); // shuffles cards

        Hand hand1 = new Hand();
        Hand hand2 = new Hand();

// deal 2 cards; why are we dealing 5 cards in blackjack?
        for(int i = 0; i < 2; i++) {
// deal that card to the hand; changed this because i essentially was giving the same object twice
            hand1.deal(deck.deal());
            hand2.deal(deck.deal());
        }


// removed flips from hand class because i do it twice here in the main
        for (Card c1 : hand1.getCards()) c1.flip();
        for (Card c2 : hand2.getCards()) c2.flip();

// should print the suits of the cards
        System.out.println(p1 + "'s cards:");
        hand1.printCards();

        System.out.println(p2 + "'s cards:");
        hand2.printCards();


        int handValue = hand1.getValue();
        int handValue2 = hand2.getValue();
        System.out.println(p1 + "'s hand is worth " + handValue);
        System.out.println(p2 + "'s hand is worth " + handValue2);

        if (handValue > 21 && handValue2 > 21) {
            System.out.println("Busted! Play Again");
        } else if (handValue > 21) {
            System.out.println(p2 + " wins!");
        } else if (handValue2 > 21) {
            System.out.println(p1 + " wins!");
        } else if (handValue > handValue2) {
            System.out.println(p1 + " wins!");
        } else if (handValue2 > handValue) {
            System.out.println(p2 + " wins!");
        } else {
            System.out.println("Tie! Play Again");
        }
    }
}


