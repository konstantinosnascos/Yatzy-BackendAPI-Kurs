package se.chasacademy;
//Spellogik(vems tur etc)
public class YatzyGame {
    private final DiceSet diceSet;
    private final ScoreCard scoreCard;
    private final AiStrategy aiStrategy;
    private final CategoryPicker categoryPicker;
    private static final int MAX_ROLLS = 3;
    private static final int TOTAL_ROUNDS = 15;

    public YatzyGame() {
        this.diceSet = new DiceSet(5);
        this.scoreCard = new ScoreCard();
        this.aiStrategy = new AiStrategy();
        this.categoryPicker = new CategoryPicker();
    }

    public void play() {

        printHeader();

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
            int score = chosen.calculate(finalDice);
            scoreCard.registerScore(chosen, score);
            printRow(chosen.getDisplayName(), finalDice, score);
        }

        printTotal();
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

    private void printHeader() {
        System.out.println("+--------------------+-----------+--------+");
        System.out.println("| Kategori           | Tarningar | Poang  |");
        System.out.println("+--------------------+-----------+--------+");
    }

    private void printRow(String category, int[] dice, int score) {
        String marker = score > 0 ? "*" : " ";
        System.out.printf("| %-18s | %9s | %4d %s |%n",
                category, formatDice(dice), score, marker);
    }

    private void printTotal() {
        System.out.println("+--------------------+-----------+--------+");
        System.out.printf("| %-18s | %9s | %4d   |%n",
                "Ovre sektion", "", scoreCard.getPointsFromNumberSection());
        System.out.printf("| %-18s | %9s | %4d   |%n",
                "Bonus", "", scoreCard.getBonus());
        System.out.printf("| %-18s | %9s | %4d   |%n",
                "TOTAL", "", scoreCard.getTotalScore());
        System.out.println("+--------------------+-----------+--------+");
    }

    private String formatDice(int[] dice) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dice.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(dice[i]);
        }
        return sb.toString();
    }
}
