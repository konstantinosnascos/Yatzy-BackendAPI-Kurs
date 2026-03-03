package se.chasacademy;
//Spellogik(vems tur etc)
public class YatzyGame {
    private final DiceSet diceSet;
    private final ScoreCard scoreCard;

    public YatzyGame() {
        this.diceSet = new DiceSet(5);
        this.scoreCard = new ScoreCard();
    }

    public void play() {

        printHeader();

        for (Category category : Category.values()){
        int[] dice = rollNew();
        int score = category.calculate(dice);
        scoreCard.registerScore(category, score);
        printRow(category.getDisplayName(), dice, score);
        }

        printTotal();
    }

    private int[] rollNew(){
        diceSet.reset();
        diceSet.rollAll();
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
