package se.chasacademy;

public class AiStrategy {

    private final GameRules gameRules = new GameRules();

    public boolean[] chooseHeld(Category category, int[] dice) {
        return switch (category) {
            case ONES -> holdNumber(dice, 1);
            case TWOS -> holdNumber(dice, 2);
            case THREES -> holdNumber(dice, 3);
            case FOURS -> holdNumber(dice, 4);
            case FIVES -> holdNumber(dice, 5);
            case SIXES -> holdNumber(dice, 6);
            case ONE_PAIR -> holdHighestPair(dice);
            case TWO_PAIR -> holdTopTwoPairs(dice, 2);
            case THREE_OF_A_KIND -> holdForNOfAKind(dice, 3);
            case FOUR_OF_A_KIND, YATZY -> holdForNOfAKind(dice, 4);
            case CHANCE -> holdAbove(dice, 4);
            case SMALL_STRAIGHT -> holdForStraight(dice, 1);
            case BIG_STRAIGHT -> holdForStraight(dice, 2);
            case FULL_HOUSE -> holdTopTwoPairs(dice, 3);
        };
    }

    private int[] countDice(int[] dice) {
        int[] c = new int[7];
        for (int v : dice) c[v]++;
        return c;
    }

    private int findHighest(int[] counts, int minCount, int exclude) {
        for (int i = 6; i >= 1; i--)
            if (counts[i] >= minCount && i != exclude) return i;
        return 0;
    }

    private boolean[] holdNumber(int[] dice, int number) {
        boolean[] hold = new boolean[dice.length];
        for (int i = 0; i < dice.length; i++)
            hold[i] = dice[i] == number;
        return hold;
    }

    private boolean[] holdAbove(int[] dice, int threshold) {
        boolean[] hold = new boolean[dice.length];
        for (int i = 0; i < dice.length; i++)
            hold[i] = dice[i] > threshold;
        return hold;
    }

    private boolean[] holdHighestPair(int[] dice) {
        int score = gameRules.onePair(dice);
        int target = score > 0 ? score / 2 : 6;
        boolean[] hold = new boolean[dice.length];
        for (int i = 0; i < dice.length; i++)
            hold[i] = dice[i] == target || dice[i] == 6;
        return hold;
    }

    private boolean[] holdTopTwoPairs(int[] dice, int maxPerValue) {
        int[] counts = countDice(dice);
        int first = findHighest(counts, 2, 0);
        int second = findHighest(counts, 2, first);
        boolean[] hold = new boolean[dice.length];
        int[] held = new int[7];
        for (int i = 0; i < dice.length; i++) {
            if ((dice[i] == first || dice[i] == second)
                    && held[dice[i]] < maxPerValue) {
                hold[i] = true;
                held[dice[i]]++;
            }
        }
        return hold;
    }

    private boolean[] holdForNOfAKind(int[] dice, int n) {
        int[] counts = countDice(dice);
        for (int target = n; target >= 2; target--) {
            int val = findHighest(counts, target, 0);
            if (val > 0) return holdNumber(dice, val);
        }
        return new boolean[dice.length];
    }

    private boolean[] holdForStraight(int[] dice, int start) {
        boolean[] hold = new boolean[dice.length];
        boolean[] needed = new boolean[7];
        for (int i = start; i < start + 5; i++) needed[i] = true;
        for (int i = 0; i < dice.length; i++) {
            if (needed[dice[i]]) {
                hold[i] = true;
                needed[dice[i]] = false;
            }
        }
        return hold;
    }
}