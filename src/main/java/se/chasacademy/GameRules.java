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

    public int twoPair(int[] dice) {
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
        int smallStraight = 15;
        int check1 = 0;
        int check2 = 0;
        int check3 = 0;
        int check4 = 0;
        int check5 = 0;

        for (int i = 0; i <= dice.length - 1; i++) {
            if (dice[i] == 1) {
                check1++;
            } else if (dice[i] == 2) {
                check2++;
            } else if (dice[i] == 3) {
                check3++;
            }  else if (dice[i] == 4) {
                check4++;
            }  else if (dice[i] == 5) {
                check5++;
            }
        }
        if (check1 == check2 && check2 == check3 && check3 == check4 && check4 == check5 && check5 == 1) {
            return smallStraight;
        }
        return 0;
    }

    public int bigStraight(int[] dice){
        int bigStraight = 20;
        return bigStraight;
    }
}
