package se.chasacademy;

public class Main {
    public static void main(String[] args) {

        YatzyGame game = new YatzyGame();
        game.play();


//        System.out.println(Category.ONES.getDisplayName());
//        testDie();
//        testDiceSet();
//        testGameRules();
//        testScoreCard();

    }


    public static void testDie(){
        Die die = new Die();
        die.roll();
        System.out.println("Efter rullning:" + die);

        die.setHeld(true);
        int valueBeforeRoll = die.getValue();
        die.roll();
        System.out.println("Efter rullad ska vara held=true" + die);
        System.out.println("Om vardet andras ska vara false: " + (valueBeforeRoll != die.getValue()));
    }

    public static void testDiceSet(){
        DiceSet diceSet = new DiceSet(5);

        diceSet.rollAll();
        System.out.println(diceSet);

        diceSet.getDice().getFirst().setHeld(true);
        System.out.println("Haller forsta tarningen(och forsta tarningen andras till held=true)");
        diceSet.rollAll();
        System.out.println(diceSet);

        int[] values = diceSet.getDiceValues();
        System.out.println("Varden visas som array");
        for (int v : values){
            System.out.println(v);
        }

    }

    public static void testGameRules() {
        GameRules rules = new GameRules();
        int[] testDice = {3, 3, 1, 2, 4};
        int[] testDice2 = {6, 6, 1, 5, 5};

        System.out.println("Treor: " + rules.sumOfNumber(testDice, 3));
        System.out.println("Ettor: " + rules.sumOfNumber(testDice, 1));
        System.out.println("Sexor: " + rules.sumOfNumber(testDice, 6));

        System.out.println("Ett par (3,3): " + rules.onePair(testDice));
        System.out.println("Ett par (6,6): " + rules.onePair(testDice2));

        int[] ettPar = {6, 6, 1, 2, 3};
        System.out.println("Tva par (ett par, ska bli 0): " + rules.twoPair(ettPar));
        System.out.println("Tva par(testDice2(6 och 5) ska bli 22): " + rules.twoPair(testDice2));

        int[] testDice3 = {4, 4, 4, 2, 1};

        System.out.println("Tretal (4,4,4): " + rules.threeOfAKind(testDice3));
        System.out.println("Tretal (null): " + rules.threeOfAKind(testDice));

        int[] testDice4 = {5, 5, 5, 2, 5};

        System.out.println("Fyrtal (5,5,5,5): " + rules.fourOfAKind(testDice4));
        System.out.println("Fyrtal (null): " + rules.fourOfAKind(testDice));

        int[] fullHouse = {3, 3, 3, 5, 5};
        int[] noFullHouse = {3, 3, 3, 1, 2};

        System.out.println("Fullhus: " + rules.fullHouse(fullHouse));
        System.out.println("Inget fullhus: " + rules.fullHouse(noFullHouse));

        System.out.println("Chans(3,3,3,5,5): " + rules.chance(fullHouse));

        int[] yatzy = {3, 3, 3, 3, 3};

        System.out.println("Yatzy(3,3,3,3,3): " + rules.yatzy(yatzy));
        System.out.println("Inte Yatzy(3,3,3,5,5): " + rules.yatzy(fullHouse));

        int[] liten = {4, 2, 3, 1, 5};
        int[] stor = {2, 6, 4, 5, 3};
        int[] ingen = {1, 2, 3, 4, 4};

        System.out.println("Liten stege: " + rules.smallStraight(liten));
        System.out.println("Stor stege: " + rules.bigStraight(stor));
        System.out.println("Ingen stege: " + rules.smallStraight(ingen));
    }

//    public static void testScoreCard() {
//        ScoreCard card = new ScoreCard();
//
//        card.registerScore("ettor", 3);
//        card.registerScore("par", 12);
//
//        System.out.println("Total: " + card.getTotalScore());
//        System.out.println("Par tillganglig: " + card.isAvailable("par"));
//        System.out.println("Treor tillganglig: " + card.isAvailable("treor"));
//
//        try {
//            card.registerScore("par", 10);
//        } catch (IllegalStateException e) {
//            System.out.println("Fel: " + e.getMessage());
//        }
//    }
}