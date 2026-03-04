package se.chasacademy;

import java.util.function.Function;

public enum Category {
    ONES("Ettor", dice -> new GameRules().sumOfNumber(dice,1)),
    TWOS("Tvaor", dice -> new GameRules().sumOfNumber(dice, 2)),
    THREES("Treor", dice -> new GameRules().sumOfNumber(dice, 3)),
    FOURS("Fyror", dice -> new GameRules().sumOfNumber(dice, 4)),
    FIVES("Femmor", dice -> new GameRules().sumOfNumber(dice, 5)),
    SIXES("Sexor", dice -> new GameRules().sumOfNumber(dice, 6)),
    ONE_PAIR("Ett par", dice -> new GameRules().onePair(dice)),
    TWO_PAIR("Tva par", dice -> new GameRules().twoPair(dice)),
    THREE_OF_A_KIND("Tretal", dice -> new GameRules().threeOfAKind(dice)),
    FOUR_OF_A_KIND("Fyrtal", dice -> new GameRules().fourOfAKind(dice)),
    FULL_HOUSE("Kak", dice -> new GameRules().fullHouse(dice)),
    SMALL_STRAIGHT("Liten stege", dice -> new GameRules().smallStraight(dice)),
    BIG_STRAIGHT("Stor stege", dice -> new GameRules().bigStraight(dice)),
    CHANCE("Chans", dice -> new GameRules().chance(dice)),
    YATZY("YATZY", dice -> new GameRules().yatzy(dice));


    private final String displayName;
    private final Function<int[], Integer> scorer;

    Category(String displayName, Function<int[], Integer> scorer) {
        this.displayName = displayName;
        this.scorer = scorer;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int calculate(int[] dice) {
        return scorer.apply(dice);
    }

    public boolean isNumberSection() {
        return this == ONES || this == TWOS || this == THREES
                || this == FOURS || this == FIVES || this == SIXES;
    }
}
