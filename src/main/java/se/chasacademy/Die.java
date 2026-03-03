package se.chasacademy;
//Skapa tärning
public class Die {

    private int value;
    private boolean held;

    public Die() {
        this.value = 1;
        this.held = false;
    }

    public void roll() {
        if (!held) {
            value = (int) (Math.random() * 6) + 1;
        }
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (value < 1 || value > 6) {
            throw new IllegalArgumentException("Value must be between 1 and 6: "  + value);
        }
        this.value = value;
    }

    public boolean isHeld() {
        return held;
    }

    public void setHeld(boolean held) {
        this.held = held;
    }

    @Override
    public String toString() {
        return "Die{" +
                "value=" + value +
                ", held=" + held +
                '}';
    }
}
