package se.chasacademy;

public class ScorePrinter {

    public void printFullScorecard(ScoreCard scoreCard) {
        printHeader();

        for (Category cat : Category.values()) {
            if (!cat.isNumberSection()) continue;
            printCategoryRow(cat, scoreCard);
        }

        printSeparator();
        printSummaryRow("Summa", scoreCard.getPointsFromNumberSection());
        printSummaryRow("Bonus", scoreCard.getBonus());
        printSeparator();

        for (Category cat : Category.values()) {
            if (cat.isNumberSection()) continue;
            printCategoryRow(cat, scoreCard);
        }

        printSeparator();
        printSummaryRow("TOTAL", scoreCard.getTotalScore());
        printSeparator();
    }

    private void printHeader() {
        printSeparator();
        System.out.printf("| %-18s | %9s | %6s |%n", "Kategori", "Tarningar", "Poang");
        printSeparator();
    }

    public void printRow(String category, int[] dice, int score) {
        String marker = score > 0 ? "*" : " ";
        System.out.printf("| %-18s | %9s | %4d %s |%n",
                category, formatDice(dice), score, marker);
    }

    private void printCategoryRow(Category cat, ScoreCard scoreCard) {
        int[] dice = scoreCard.getDice(cat);
        int score = scoreCard.getScore(cat);
        String marker = score > 0 ? "*" : " ";
        System.out.printf("| %-18s | %9s | %4d %s |%n",
                cat.getDisplayName(),
                dice.length > 0 ? formatDice(dice) : "    -    ",
                score, marker);
    }

    private void printSummaryRow(String label, int value) {
        System.out.printf("| %-18s | %9s | %4d   |%n", label, "", value);
    }

    private void printSeparator() {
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
