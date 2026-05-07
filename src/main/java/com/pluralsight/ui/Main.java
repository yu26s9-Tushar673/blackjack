package com.pluralsight.ui;

import com.pluralsight.models.Card;
import com.pluralsight.models.Deck;
import com.pluralsight.models.Hand;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public void main() {
        blackjack();
    }

    public void blackjack(){
        System.out.println("---------- Blackjack ----------\n\n");

        int numberOfPlayers = Console.promptForInt("How many players?");

        String[] playerNames = new String[numberOfPlayers];

        //for each player prompt for name.
        for(int i = 0; i < playerNames.length ; i++){
            playerNames[i] = Console.promptForString("What is the name of player " + (i + 1) + ": ");
        }

//        for(String player : playerNames){
//            System.out.println(player);
//        }

        Deck deck = new Deck();
        deck.shuffle();

        Hand[] hands = new Hand[numberOfPlayers];

        for(int i = 0; i < playerNames.length; i++){
            hands[i] = new Hand();
            Card c1 = deck.dealFrom();
            Card c2 = deck.dealFrom();
            hands[i].dealInto(c1);
            hands[i].dealInto(c2);
            System.out.println(playerNames[i] + "'s Cards drawn: ");
            c1.flip();
            System.out.println(c1.getSuit());
            System.out.println(c1.getValue());
            c1.flip();
            c2.flip();
            System.out.println(c2.getSuit());
            System.out.println(c2.getValue() + "\n");
            c2.flip();
        }

        for(int i = 0; i < playerNames.length; i++){
            System.out.printf("%s has %d points in their hand.\n", playerNames[i], hands[i].getValue());
        }

        int highscore = -1;
        for (int i = 0; i < playerNames.length; i++) {
            if (hands[i].getValue() > highscore) {
                highscore = hands[i].getValue();
            }
        }

        List<String> winners = new ArrayList<>();
        for (int i = 0; i < playerNames.length; i++) {
            if (hands[i].getValue() == highscore) {
                winners.add(playerNames[i]);
            }
        }

        System.out.println("Winner(s): ");
        if (winners.size() == 1) {
            System.out.println(winners.get(0));
        }

    }
}
