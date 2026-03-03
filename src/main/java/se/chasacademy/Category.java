package se.chasacademy;

public enum Category {
    ONES("Ettor"),
    TWOS("Tvaor"),
    THREES("Treor"),
    FOURS("Fyror"),
    FIVES("Femmor"),
    SIXES("Sexor"),
    ONE_PAIR("Ett par"),
    TWO_PAIR("Tva par"),
    THREE_OF_A_KIND("Tretal"),
    FOUR_OF_A_KIND("Fyrtal"),
    FULL_HOUSE("Kak"),
    SMALL_STRAIGHT("Liten stege"),
    BIG_STRAIGHT("Stor stege"),
    CHANCE("Chans"),
    YATZY("YATZY");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
