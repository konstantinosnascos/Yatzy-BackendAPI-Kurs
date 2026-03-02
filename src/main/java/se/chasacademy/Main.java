package se.chasacademy;

public class Main {
    public static void main(String[] args) {

         testDie();
         testDiceSet();
         testGameRules();
//        int[] testNumbers = {2, 5, 2, 5, 6, 1};
//
//        for (int number = 6; number > 0; number--) {
//            int count = 0;
//            for (int value : testNumbers) {
//                if (value == number) {
//                    count++;
//                }
//            }
//            if (count == 2) {
//                System.out.println( number * 2);
//                return;
//            }
//        }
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

        System.out.println("Treor: " + rules.sumOfNumber(testDice, 3)); // 6
        System.out.println("Ettor: " + rules.sumOfNumber(testDice, 1)); // 1
        System.out.println("Sexor: " + rules.sumOfNumber(testDice, 6)); // 0
    }


}