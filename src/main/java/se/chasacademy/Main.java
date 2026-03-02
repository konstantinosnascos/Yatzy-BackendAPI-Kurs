package se.chasacademy;

public class Main {
    public static void main(String[] args) {

        Die die = new Die();
        die.roll();
        System.out.println("Efter rullning:" + die);

        die.setHeld(true);
        int valueBeforeRoll = die.getValue();
        die.roll();
        System.out.println("Efter rullad ska vara held=true" + die);
        System.out.println("Om vardet andras ska vara false: " + (valueBeforeRoll != die.getValue()));
    }
}