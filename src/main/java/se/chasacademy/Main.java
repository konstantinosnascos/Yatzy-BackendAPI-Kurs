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
            System.out.println("  Tarning " + (i + 1) + ": " + dice[i] + " -> " + (holds[i] ? "HALL" : "RULLA"));
        }

        holds = ai.chooseHeld(Category.ONES, dice);
        System.out.println("\nHaller (ettor): ");
        for (int i = 0; i < holds.length; i++) {
            System.out.println("  Tarning " + (i + 1) + ": " + dice[i] + " -> " + (holds[i] ? "HALL" : "RULLA"));
        }

        // Testa med sexor - ska inte hålla något
        holds = ai.chooseHeld(Category.SIXES, dice);
        System.out.println("\nHaller (sexor): ");
        for (int i = 0; i < holds.length; i++) {
            System.out.println("  Tarning " + (i + 1) + ": " + dice[i] + " -> " + (holds[i] ? "HALL" : "RULLA"));
        }
    }
}