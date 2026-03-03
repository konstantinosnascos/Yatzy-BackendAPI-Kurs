package se.chasacademy;

public class Main {
    public static void main(String[] args) {
//        YatzyGame game = new YatzyGame();
//        game.play();

        testAiStrategy();

    }

    public static void testAiStrategy() {
        AiStrategy ai = new AiStrategy();

        int[] dice = {3, 1, 3, 5, 3};

        boolean[] holds = ai.chooseHeld(Category.THREES, dice);

        System.out.println("Tarningar: ");
        for (int d : dice) {
            System.out.print(d + " ");
        }
        System.out.println();

        System.out.println("Haller (treor): ");
        for (int i = 0; i < holds.length; i++) {
            System.out.println("  Tarning " + (i + 1) + ": " + dice[i] + " -> " + (holds[i] ? "Hall" : "Kasta"));
        }
    }
}