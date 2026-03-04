package se.chasacademy;

public class CategoryPicker {

    public Category chooseCategory(int[] dice, ScoreCard scoreCard){
        if (scoreCard.isAvailable(Category.YATZY) && hasThreeOrMore(dice)) {
            return Category.YATZY;
        }
        Category bestNumber = chooseBestNumbers(dice, scoreCard);
        if (bestNumber != null) {
            return bestNumber;
        }

        Category straight = checkStraight(dice, scoreCard);
        if (straight != null) {
            return straight;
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

    private Category checkStraight(int[] dice, ScoreCard scoreCard){
        int[] counts = new int[7];
        for (int value : dice){
            counts[value]++;
        }
        for(int i = 1; i < 7; i++){
            if(counts[i] >= 2){
                return null;
            }
        }
        if (scoreCard.isAvailable(Category.BIG_STRAIGHT) && counts[6] >= 1) {
            return Category.BIG_STRAIGHT;
        }

        if (scoreCard.isAvailable(Category.SMALL_STRAIGHT) && counts[1] >= 1) {
            return Category.SMALL_STRAIGHT;
        }

        return null;
    }

    private boolean hasThreeOrMore(int[] dice) {
        int[] counts = new int[7];
        for (int v : dice) {
            counts[v]++;
        }
        for (int i = 1; i <= 6; i++) {
            if (counts[i] >= 3) {
                return true;
            }
        }
        return false;
    }

    public Category chooseScoringCategory(int[] dice, ScoreCard scoreCard, Category category){
        if (category.calculate(dice)>0){
            return category;
        }

        Category best = null;
        int bestScore = -1;
        for(Category cat : Category.values()){
            if(!scoreCard.isAvailable(cat)) continue;
            int score = cat.calculate(dice);
            if (score > bestScore) {
                bestScore = score;
                best = cat;
            }
        }
        return best;
    }
}
