package se.chasacademy;

public class AiStrategy {

    public boolean[] chooseHeld(Category category, int[] dice){

        return switch (category) {
            case ONES -> holdNumber(dice, 1);
            case TWOS -> holdNumber(dice, 2);
            case THREES -> holdNumber(dice, 3);
            case FOURS -> holdNumber(dice, 4);
            case FIVES -> holdNumber(dice, 5);
            case SIXES -> holdNumber(dice, 6);
            case ONE_PAIR -> holdHighestPair(dice);
            case TWO_PAIR -> holdTwoPair(dice);
            case THREE_OF_A_KIND -> holdForThree(dice);
            case FOUR_OF_A_KIND -> holdForFour(dice, 4);
            case CHANCE -> holdForHighChance(dice);
            case SMALL_STRAIGHT -> holdForStraight(dice, 1);
            case BIG_STRAIGHT ->  holdForStraight(dice, 2);
            case FULL_HOUSE ->  holdForFullHouse(dice);
            case YATZY -> holdForFour(dice, 5);

        };
    }

    private boolean[] holdNumber(int[] dice, int number){
        boolean[] hold = new boolean[dice.length];
        for (int i = 0; i < dice.length; i++){
            hold[i] = dice[i] == number;
        }
        return hold;
    }

    private boolean[] holdHighestPair(int[] dice){
        return new boolean[dice.length];
    }

    private boolean[] holdTwoPair(int[] dice){
        return new boolean[dice.length];
    }

    private boolean[] holdForThree(int[] dice){
        return new boolean[dice.length];
    }

    private boolean[] holdForFour(int[] dice, int number){
        return new boolean[dice.length];
    }

    private boolean[] holdForFullHouse(int[] dice){
        return new boolean[dice.length];
    }

    private boolean[] holdForStraight(int[] dice, int number){
        return new boolean[dice.length];
    }

    private boolean[] holdForHighChance(int[] dice){
        return new boolean[dice.length];
    }
}
