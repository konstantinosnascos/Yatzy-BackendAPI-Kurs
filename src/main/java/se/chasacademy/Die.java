package se.chasacademy;
//Skapa tärning
public class Die {

    private int value;
    private boolean held;

    public Die(int value, boolean held) {
        this.value = value;
        this.held = held;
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
