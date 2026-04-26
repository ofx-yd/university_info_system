package poker.game;

import poker.model.*;
import poker.util.HandEvaluator;

import java.util.*;

public class PokerGame {

    private final List<Player> players = new ArrayList<>();
    private Deck deck;

    public void startGame() {
        deck = new Deck();
        deck.shuffle();

        players.add(new Player("Yidnekachew"));
        players.add(new Player("MR.Getnet"));

        dealCards();
        showHands();
        decideWinner();
    }

    private void dealCards() {
        for (int i = 0; i < 5; i++) {
            for (Player p : players) {
                p.addCard(deck.draw());
            }
        }
    }

    private void showHands() {
        for (Player p : players) {
            p.showHand();
            System.out.println();
        }
    }

    private void decideWinner() {
        Player bestPlayer = null;
        HandRank bestRank = null;

        for (Player p : players) {
            HandRank rank = HandEvaluator.evaluate(p.getHand());
            System.out.println(p.getName() + " has: " + rank);

            if (bestRank == null || rank.ordinal() > bestRank.ordinal()) {
                bestRank = rank;
                bestPlayer = p;
            }
        }

        System.out.println("\nWinner is: " + bestPlayer.getName());
    }
}