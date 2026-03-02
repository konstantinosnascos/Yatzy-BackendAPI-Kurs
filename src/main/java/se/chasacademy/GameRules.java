package se.chasacademy;
//kategoriregler
public class GameRules {

    public int sumOfNumber(int[] dice, int number) {
        int sum = 0;
        for (int value : dice) {
            if (value == number) {
                sum += value;
            }
        }
        return sum;
    }

    public int onePair(int[] dice){
        int sum = 0;

        for (int number = 6; number > 0; number--) {
            int count = 0;
            for (int value : dice) {
                if (value == number) {
                    count++;
                }
            }
            if (count >= 2) {
                return number * 2;
            }
        }
        return sum;
    }

    public int twoPair(int[] dice){
        int sum = 0;
        return sum;
    }

    public int threeOfAKind(int[] dice){
        int sum = 0;
        return sum;
    }

    public int fourOfAKind(int[] dice){
        int sum = 0;
        return sum;
    }

    public int chance(int[] dice){
        int sum = 0;
        return sum;
    }

    public int fullHouse(int[] dice){
        int sum = 0;
        return sum;
    }

    public int yatzy(int[] dice){
        int yatzy = 50;
        return yatzy;
    }

    public int smallStraight(int[] dice){
        int smallStraight = 15;
        return smallStraight;
    }

    public int bigStraight(int[] dice){
        int bigStraight = 20;
        return bigStraight;
    }
}
