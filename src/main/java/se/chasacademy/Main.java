package se.chasacademy;

public class Main {
    public static void main(String[] args) {

        testDie();
        testDiceSet();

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


}