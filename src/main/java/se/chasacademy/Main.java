package se.chasacademy;

public class Main {
    public static void main(String[] args) {

        Die die = new Die(1, false);
        die.roll();
        System.out.println("Efter rullning:" + die);

    }
}