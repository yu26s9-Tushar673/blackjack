package com.pluralsight.models;

import java.util.ArrayList;

public class Hand
{
    private ArrayList<Card> cards = new ArrayList<>();;
    private String nameOfHand;

    public Hand() {

    }
    public String getNameOfHand() {
        return nameOfHand;
    }

    public void setNameOfHand(String nameOfHand) {
        this.nameOfHand = nameOfHand;
    }

    public void dealInto(Card card)
    {   cards.add(card);   }

    public int getSize()
    {   return cards.size();   }

    public int getValue() {
        int val = 0;

        for (Card card: cards) {
            if (card.isFaceUp()){
                val += card.getPointValue();
            } else {
                card.flip();
                val += card.getPointValue();
                card.flip();
            }
        }
        return val;
    }

}
