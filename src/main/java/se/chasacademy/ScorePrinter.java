package se.chasacademy;

public class ScorePrinter {
    public void printHeader() {
        System.out.println("+--------------------+-----------+--------+");
        System.out.println("| Kategori           | Tarningar | Poang  |");
        System.out.println("+--------------------+-----------+--------+");
    }

    public void printRow(String category, int[] dice, int score) {
        String marker = score > 0 ? "*" : " ";
        System.out.printf("| %-18s | %9s | %4d %s |%n",
                category, formatDice(dice), score, marker);
    }

    public void printTotal(ScoreCard scoreCard) {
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
