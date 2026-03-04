package se.chasacademy;

public class AiStrategy {

    private final GameRules gameRules = new GameRules();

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
            case FOUR_OF_A_KIND, YATZY -> holdForFour(dice);
            case CHANCE -> holdForHighChance(dice);
            case SMALL_STRAIGHT -> holdForStraight(dice, 1);
            case BIG_STRAIGHT ->  holdForStraight(dice, 2);
            case FULL_HOUSE ->  holdForFullHouse(dice);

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
        boolean[] hold = new boolean[dice.length];
        int score = gameRules.onePair(dice);

        if (score > 0 ) {
            int dieValue = score / 2;
            for (int i = 0; i < dice.length; i++){
                hold[i] = dice[i] == dieValue || dice[i] == 6;
            }
        } else {
            for (int i = 0; i < dice.length; i++){
                hold[i] = dice[i] == 6;
            }
            return hold;
        }
        return hold;
    }

    private boolean[] holdHighestPairOnly(int[] dice){
        boolean[] hold = new boolean[dice.length];
        int score = gameRules.onePair(dice);

        if (score > 0 ) {
            int dieValue = score / 2;
            for (int i = 0; i < dice.length; i++){
                hold[i] = dice[i] == dieValue;
            }
        }
        return hold;
    }

    private boolean[] holdTwoPair(int[] dice){
//        int count = 2;
//        int[] counts = new int[7];
//        for (int value : dice){
//            counts[value]++;
//        }
//        boolean[] hold = new boolean[dice.length];
//
//        for (int i = 0; i < dice.length; i++){
//            hold[i] = counts[dice[i]] >= count;
//
//        }
//            return hold;
        //detta fungerade inte för jag kunde då hålla mot 4 av en sort istället för 2 av 2

        boolean[] hold = new boolean[dice.length];
        int[] counts = new int[7];
        for (int value : dice){
            counts[value]++;
        }

        int firstPair = 0;
        for (int i = 6; i >= 1; i--){
            if(counts[i] >= 2){
                firstPair = i;
                break;
            }
        }
        int secondPair = 0;
        for (int i = 6; i >= 1; i--){
            if(counts[i] >= 2 && i != firstPair){
                secondPair = i;
                break;
            }
        }

        int[] holds = new int[7];
        for (int i = 0; i < dice.length; i++){
            if(dice[i] == firstPair && holds[firstPair] < 2){
                hold[i] = true;
                holds[firstPair]++;
            } else if (dice[i] == secondPair && holds[secondPair] < 2) {
                hold[i] = true;
                holds[secondPair]++;
            }
        }
        return hold;
    }

    private boolean[] holdForThree(int[] dice){
        boolean[] hold = new boolean[dice.length];
        int score = gameRules.threeOfAKind(dice);

        if (score > 0 ) {
            int dieValue = score / 3;
            for (int i = 0; i < dice.length; i++){
                hold[i] = dice[i] == dieValue;
            }
        } else {
            hold = holdHighestPairOnly(dice);
        }
        return hold;
    }

    private boolean[] holdForFour(int[] dice){
        boolean[] hold = new boolean[dice.length];
        int score = gameRules.fourOfAKind(dice);

        if (score > 0) {
            int dieValue = score / 4;
            for (int i = 0; i < dice.length; i++) {
                hold[i] = dice[i] == dieValue;
            }
        } else {
            hold = holdForThree(dice);
        }
        return hold;
    }

    private boolean[] holdForFullHouse(int[] dice){
        boolean[] hold = new boolean[dice.length];
        int[] counts = new int[7];
        for (int value : dice){
            counts[value]++;
        }

        int firstPair = 0;
        for (int i = 6; i >= 1; i--){
            if(counts[i] >= 2){
                firstPair = i;
                break;
            }
        }
        int secondPair = 0;
        for (int i = 6; i >= 1; i--){
            if(counts[i] >= 2 && i != firstPair){
                secondPair = i;
                break;
            }
        }

        int[] holds = new int[7];
        for (int i = 0; i < dice.length; i++){
            if(dice[i] == firstPair && holds[firstPair] < 3){
                hold[i] = true;
                holds[firstPair]++;
            } else if (dice[i] == secondPair && holds[secondPair] < 3) {
                hold[i] = true;
                holds[secondPair]++;
            }
        }
        return hold;
    }

    private boolean[] holdForStraight(int[] dice, int number){
        boolean[] hold = new boolean[dice.length];
        boolean[] needed = new boolean[7];

        for (int i = number; i < number + 5; i++){
            needed[i] = true;
        }

        for (int i = 0; i < dice.length; i++){
            if(needed[dice[i]]){
                hold[i] = true;
                needed[dice[i]] = false;
            }
        }
        return hold;
    }

    private boolean[] holdForHighChance(int[] dice){
        boolean[] hold = new boolean[dice.length];
        for (int i = 0; i < dice.length; i++){
            hold[i] = dice[i] > 4;
        }
        return hold;
    }

    public Category chooseCategory(int[] dice, ScoreCard scoreCard){
        Category bestNumber = chooseBestNumbers(dice, scoreCard);
        if (bestNumber != null) {
            return bestNumber;
        }
        for (Category category : Category.values()) {
            if (!category.isNumberSection() && scoreCard.isAvailable(category)) {
                return category;
            }
        }
        for(Category category : Category.values()){
            if(scoreCard.isAvailable(category)){
                return category;
            }
        }

        throw new IllegalStateException("No categories available");
    }

    public Category chooseBestNumbers(int[] dice, ScoreCard scoreCard){
        int[] counts = new int[7];
        for (int value : dice){
            counts[value]++;
        }

        int bestValue = -1;
        int bestCount = 0;
        for (int i = 6; i >= 1; i--){
            if (counts[i] > bestCount) {
                bestCount = counts[i];
                bestValue = i;
            }
        }
        Category target = numberToCategory(bestValue);
        if (target != null && scoreCard.isAvailable(target)) {
            return target;
        }
        for (int i = 6; i >= 1; i--){
            Category category = numberToCategory(i);
            if (category != null && scoreCard.isAvailable(category) && counts[i] >=2) {
                return category;
            }
        }
        return null;
    }

    private Category numberToCategory(int value){
        return switch (value){
            case 1 -> Category.ONES;
            case 2 -> Category.TWOS;
            case 3 -> Category.THREES;
            case 4 -> Category.FOURS;
            case 5 -> Category.FIVES;
            case 6 -> Category.SIXES;
            default -> null;
        };
    }
}
