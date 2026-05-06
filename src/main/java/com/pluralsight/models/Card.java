package com.pluralsight.models;

import java.util.Objects;

public class Card
{
    private String suit;
    private String value;
    private boolean isFaceUp;

    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
        this.isFaceUp = false;
    }

    public String getSuit() {
        if (isFaceUp)
        {   return suit;   }
        else {   return  "#";  }
    }

    public String getValue() {
        if (isFaceUp)
        {   return value;   }
        else {   return "#";   }
    }

    public int getPointValue() {
        if (isFaceUp) {
            return switch (this.value) {
                case "A" -> 11;
                case "J", "Q", "K" -> 10;
                default -> Integer.parseInt(this.value);
            };
        }
        return 0;
    }

    public boolean isFaceUp()
    {   return isFaceUp;    }

    public void flip()
    {   isFaceUp = !isFaceUp;   }
}
