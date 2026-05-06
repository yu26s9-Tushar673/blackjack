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
            if (this.getValue().equals("1"))  {   return 1;   }
            if (this.getValue().equals("2"))  {   return 2;   }
            if (this.getValue().equals("3"))  {   return 3;   }
            if (this.getValue().equals("4"))  {   return 4;   }
            if (this.getValue().equals("5"))  {   return 5;   }
            if (this.getValue().equals("6"))  {   return 6;   }
            if (this.getValue().equals("7"))  {   return 7;   }
            if (this.getValue().equals("8"))  {   return 8;   }
            if (this.getValue().equals("9"))  {   return 9;   }
            if (this.getValue().equalsIgnoreCase("J")
                    || this.getValue().equalsIgnoreCase("K")
                    || this.getValue().equalsIgnoreCase("Q"))  { return 10;  }
            if (this.getValue().equalsIgnoreCase("A"))  {return  11;  }
        }
        return 0;
    }

    public boolean isFaceUp()
    {   return isFaceUp;    }

    public void flip()
    {   isFaceUp = !isFaceUp;   }
}
