package com.pluralsight;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand(){
        cards = new ArrayList<>();
    }
    // A Card is dealt to the Hand and the Hand is responsible
// to store the card
    public void deal(Card card){
        cards.add(card);
    }
    public int getSize(){
        return cards.size();
    }
    // The Hand uses the methods of each card to determine
// the value of each card - and adds up all values
    public int getValue(){
        int value = 0;
        int aceCount = 0;

        for(Card card: cards) {
            int points = card.getPointValue();// turn the card over to see the value

            if (points == 11) {
                aceCount++;
            }
            value += points;
        }
         while (value > 21 && aceCount > 0) {
             value -= 10;
             aceCount--;
        }
        return value;
    }
    public ArrayList<Card> getCards() {
        return cards;
    }
    public void printCards() {
        for (Card card : cards) {
            System.out.println(card.getValue() + " of " + card.getSuit());
        }
    }
}


