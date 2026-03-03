package se.chasacademy;

import java.util.ArrayList;
import java.util.List;

//Skapa 6 ätrningar
public class DiceSet {
    private List<Die> dice;

    public DiceSet(int count){
        if (count < 1) {
            throw new IllegalArgumentException("Need at least 1 die: "  + count);
        }
        dice = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            dice.add(new Die());
        }
    }

    public void rollAll(){
        for (Die die : dice){
            die.roll();
        }
    }

    public List<Die> getDice(){
        return dice;
    }

    public int[] getDiceValues(){
        int[] values = new int[dice.size()];
        for (int i = 0; i < dice.size(); i++){
            values[i] = dice.get(i).getValue();
        }
        return values;
    }

    public void reset(){
        for(Die die : dice){
            die.setHeld(false);
        }
    }

    public void useHold(boolean[] hold){
        for (int i = 0; i < dice.size(); i++) {
            dice.get(i).setHeld(hold[i]);
        }
    }

    @Override
    public String toString() {
        return "DiceSet{" +
                "dice=" + dice +
                '}';
    }
}