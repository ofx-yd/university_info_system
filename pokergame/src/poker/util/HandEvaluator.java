package poker.util;

import poker.model.*;

import java.util.*;

public class HandEvaluator {

    public static HandRank evaluate(List<Card> hand) {
        Map<String, Integer> count = new HashMap<>();

        for (Card c : hand) {
            count.put(c.getRank(), count.getOrDefault(c.getRank(), 0) + 1);
        }

        Collection<Integer> values = count.values();

        if (values.contains(3)) {
            return HandRank.THREE_OF_A_KIND;
        }

        int pairCount = 0;
        for (int v : values) {
            if (v == 2) pairCount++;
        }

        if (pairCount == 2) return HandRank.TWO_PAIR;
        if (pairCount == 1) return HandRank.ONE_PAIR;

        return HandRank.HIGH_CARD;
    }
}