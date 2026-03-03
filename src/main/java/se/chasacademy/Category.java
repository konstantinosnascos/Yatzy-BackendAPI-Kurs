package se.chasacademy;

import java.util.function.Function;

public enum Category {
    ONES("Ettor", dice -> new GameRules().sumOfNumber(dice,1)),
    TWOS("Tvaor",dice -> new GameRules().sumOfNumber(dice, 2));


    private final String displayName;
    private final Function<int[], Integer> scorer;

    Category(String displayName, Function<int[], Integer> scorer) {
        this.displayName = displayName;
        this.scorer = scorer;
    }

    public String getDisplayName() {
        return displayName;
    }
}
