package se.chasacademy;
//Spellogik(vems tur etc)
public class YatzyGame {
    private final DiceSet diceSet;
    private final GameRules rules;

    public YatzyGame() {
        this.diceSet = new DiceSet(5);
        this.rules = new GameRules();
    }

    public void play() {
        diceSet.rollAll();
        int[] dice = diceSet.getDiceValues();

        showDice(dice);
        showResults(dice);
    }

    private void showDice(int[] dice) {
        System.out.print("Tarningar: [");
        for ( int value : dice ) {
            System.out.print(value + " ");
        }
        System.out.println("]");
    }

    private void showResults(int[] dice) {
        System.out.println("\n+--------------------+--------+");
        System.out.println("| Kategori           | Poang  |");
        System.out.println("+--------------------+--------+");

        printRow("Ettor",          rules.sumOfNumber(dice, 1));
        printRow("Tvaor",          rules.sumOfNumber(dice, 2));
        printRow("Treor",          rules.sumOfNumber(dice, 3));
        printRow("Fyror",          rules.sumOfNumber(dice, 4));
        printRow("Femmor",         rules.sumOfNumber(dice, 5));
        printRow("Sexor",          rules.sumOfNumber(dice, 6));

        System.out.println("+--------------------+--------+");

        printRow("Ett par",        rules.onePair(dice));
        printRow("Tva par",        rules.twoPair(dice));
        printRow("Tretal",         rules.threeOfAKind(dice));
        printRow("Fyrtal",         rules.fourOfAKind(dice));
        printRow("Kak",            rules.fullHouse(dice));
        printRow("Liten stege",    rules.smallStraight(dice));
        printRow("Stor stege",     rules.bigStraight(dice));
        printRow("Chans",          rules.chance(dice));
        printRow("YATZY",          rules.yatzy(dice));
        printRow("Total",          rules.yatzy(dice));

        System.out.println("+--------------------+--------+");
    }

    private void printRow(String category, int score) {
        String marker = score > 0 ? "*" : " ";
        System.out.printf("| %-18s | %4d %s |%n", category, score, marker);
    }
}
