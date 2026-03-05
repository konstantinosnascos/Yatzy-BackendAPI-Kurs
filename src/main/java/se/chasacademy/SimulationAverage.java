package se.chasacademy;

import java.util.Map;
import java.util.LinkedHashMap;

public class SimulationAverage {

    public void runSimulation(int numberOfGames) {
        Map<Category, Long> totals = new LinkedHashMap<>();
        for (Category cat : Category.values()) {
            totals.put(cat, 0L);
        }
        long totalScore = 0;
        long totalBonus = 0;

        for (int game = 0; game < numberOfGames; game++) {
            ScoreCard card = playOneGame();

            for (Category cat : Category.values()) {
                totals.merge(cat, (long) card.getScore(cat), Long::sum);
            }
            totalBonus += card.getBonus();
            totalScore += card.getTotalScore();
        }

        printAverages(totals, totalBonus, totalScore, numberOfGames);
    }

    private ScoreCard playOneGame() {
        DiceSet diceSet = new DiceSet(5);
        ScoreCard scoreCard = new ScoreCard();
        AiStrategy aiStrategy = new AiStrategy();
        CategoryPicker picker = new CategoryPicker();

        for (int round = 0; round < 15; round++) {
            diceSet.reset();
            diceSet.rollAll();

            int[] current = diceSet.getDiceValues();
            Category chosen = picker.chooseCategory(current, scoreCard);

            for (int roll = 1; roll < 3; roll++) {
                current = diceSet.getDiceValues();
                boolean[] hold = aiStrategy.chooseHeld(chosen, current);
                diceSet.useHold(hold);
                diceSet.rollAll();
            }

            diceSet.reset();
            int[] finalDice = diceSet.getDiceValues();
            Category finalChosen = picker.chooseScoringCategory(
                    finalDice, scoreCard, chosen);
            int score = finalChosen.calculate(finalDice);
            scoreCard.registerScore(finalChosen, score, finalDice);
        }
        return scoreCard;
    }

    private void printAverages(Map<Category, Long> totals,
                               long totalBonus, long totalScore,
                               int games) {
        System.out.println("+--------------------+--------+");
        System.out.printf("| %-18s | %6s |%n", "Kategori", "Snitt");
        System.out.println("+--------------------+--------+");

        for (Category cat : Category.values()) {
            double avg = (double) totals.get(cat) / games;
            System.out.printf("| %-18s | %6.1f |%n",
                    cat.getDisplayName(), avg);

            // Injicera summa+bonus efter sexor
            if (cat == Category.SIXES) {
                long upperSum = 0;
                for (Category c : Category.values()) {
                    if (c.isNumberSection()) upperSum += totals.get(c);
                }
                System.out.println("+--------------------+--------+");
                System.out.printf("| %-18s | %6.1f |%n",
                        "Summa", (double) upperSum / games);
                System.out.printf("| %-18s | %6.1f |%n",
                        "Bonus", (double) totalBonus / games);
                System.out.println("+--------------------+--------+");
            }
        }

        System.out.println("+--------------------+--------+");
        System.out.printf("| %-18s | %6.1f |%n",
                "TOTAL", (double) totalScore / games);
        System.out.println("+--------------------+--------+");
    }
}