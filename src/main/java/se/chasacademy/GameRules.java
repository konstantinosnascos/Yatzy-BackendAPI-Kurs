package se.chasacademy;
//kategoriregler
public class GameRules {

    public int sumOfNumber(int[] dice, int number) {
        validateDice(dice);
        int sum = 0;
        for (int value : dice) {
            if (value == number) {
                sum += value;
            }
        }
        return sum;
    }

    public int onePair(int[] dice){
        validateDice(dice);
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

    public int twoPair(int[] dice) {
        validateDice(dice);
        int firstPair = onePair(dice);
        int check = firstPair / 2;
        int secondPair = 0;

        for (int number = 6; number > 0; number--) {
            int count = 0;
            if (number == check) {
                continue;
            }
            for (int value : dice) {
                if (value == number) {
                    count++;
                }
            }
            if (count >= 2) {
                secondPair = number * 2;
                break; //(om jag ändrar till 6 tärningar)
            }
        }
        if (firstPair == 0 || secondPair == 0) {
            return 0;
        }
        return firstPair + secondPair;
    }

    public int threeOfAKind(int[] dice){
        validateDice(dice);
        int sum = 0;

        for (int number = 6; number > 0; number--) {
            int count = 0;
            for (int value : dice) {
                if (value == number) {
                    count++;
                }
            }
            if (count >= 3) {
                return number * 3;
            }
        }
        return sum;
    }

    public int fourOfAKind(int[] dice){
        validateDice(dice);
        int sum = 0;

        for (int number = 6; number > 0; number--) {
            int count = 0;
            for (int value : dice) {
                if (value == number) {
                    count++;
                }
            }
            if (count >= 4) {
                return number * 4;
            }
        }
        return sum;
    }

    public int chance(int[] dice){
        validateDice(dice);
        int sum = 0;
        for(int value : dice){
            sum+=value;
        }
        return sum;
    }

    public int fullHouse(int[] dice) {
        int firstThree = threeOfAKind(dice);
        int check = firstThree / 3;
        int firstPair = 0;

        if (firstThree == 0) {
            return 0;
        }
        for (int number = 6; number > 0; number--) {
            int count = 0;
            if (number == check) {
                continue;
            }
            for (int value : dice) {
                if (value == number) {
                    count++;
                }
            }
            if (count >= 2) {
                firstPair = number * 2;
                break;
            }
        }
        if (firstThree != 0 && firstPair != 0) {
            return firstPair + firstThree;
        }
        return 0;
    }

    public int yatzy(int[] dice){
        validateDice(dice);
        int yatzy = 50;
        int firstDie = dice[0];

        for (int value : dice) {
            if (value != firstDie) {
                return 0;
            }
        }
        return yatzy;
    }

    public int smallStraight(int[] dice){
        validateDice(dice);
        int smallStraight = 15;
        int[] counts = new int[7];
        for (int value : dice) {
            counts[value]++;
        }
        if (counts[1] >= 1 && counts[2] >= 1 && counts[3] >= 1
                && counts[4] >= 1 && counts[5] >= 1) {
            return smallStraight;
        }
        return 0;
    }

    public int bigStraight(int[] dice){
        validateDice(dice);
        int bigStraight = 20;
        int[] counts = new int[7];
        for (int value : dice) {
            counts[value]++;
        }
        if (counts[6] >= 1 && counts[2] >= 1 && counts[3] >= 1
                && counts[4] >= 1 && counts[5] >= 1) {
            return bigStraight;
        }
        return 0;
    }

    private static void validateDice(int[] dice) {
        if (dice == null || dice.length == 0) {
            throw new IllegalArgumentException("Dice-array cannot be null or empty");
        }
    }
}
