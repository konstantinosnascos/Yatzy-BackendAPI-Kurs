package se.chasacademy;
//Spellogik(vems tur etc)
public class YatzyGame {
    private final DiceSet diceSet;
    private final ScoreCard scoreCard;
    private final AiStrategy aiStrategy;
    private final CategoryPicker categoryPicker;
    private static final int MAX_ROLLS = 3;
    private static final int TOTAL_ROUNDS = 15;
    private final ScorePrinter scorePrinter;

    public YatzyGame() {
        this.diceSet = new DiceSet(5);
        this.scoreCard = new ScoreCard();
        this.aiStrategy = new AiStrategy();
        this.categoryPicker = new CategoryPicker();
        this.scorePrinter = new ScorePrinter();
    }

    public void play() {

        scorePrinter.printHeader();

        for(int round = 0; round < TOTAL_ROUNDS; round++) {
            diceSet.reset();
            diceSet.rollAll();

            int[] current =  diceSet.getDiceValues();
            Category chosen = categoryPicker.chooseCategory(current, scoreCard);

            for (int roll = 1; roll <= MAX_ROLLS; roll++) {
                current = diceSet.getDiceValues();
                boolean[] hold = aiStrategy.chooseHeld(chosen, current);
                diceSet.useHold(hold);
                diceSet.rollAll();
            }

            diceSet.reset();
            int[] finalDice = diceSet.getDiceValues();

            Category finalChosen = categoryPicker.chooseScoringCategory(finalDice, scoreCard, chosen);
            int score = finalChosen.calculate(finalDice);
            scoreCard.registerScore(finalChosen, score);
            scorePrinter.printRow(finalChosen.getDisplayName(), finalDice, score);
        }

        scorePrinter.printTotal(scoreCard);
    }

    private int[] rollNew(Category category) {
        diceSet.reset();
        diceSet.rollAll();

        for (int roll = 1; roll < MAX_ROLLS; roll++) {
            int[] current = diceSet.getDiceValues();
            boolean[] hold = aiStrategy.chooseHeld(category, current);
            diceSet.useHold(hold);
            diceSet.rollAll();
        }

        diceSet.reset();
        return diceSet.getDiceValues();
    }


}
