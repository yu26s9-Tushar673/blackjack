package com.pluralsight.models;

import java.util.ArrayList;

public class Hand
{
    private static ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void deal(Card card)
    {   cards.add(card);   }

    public int getSize()
    {   return cards.size();   }

    public int getValue() {
        int val = 0;

        for (Card card: cards) {
            card.flip();
            val += card.getPointValue();
            card.flip();
        }
        return val;
    }

}
