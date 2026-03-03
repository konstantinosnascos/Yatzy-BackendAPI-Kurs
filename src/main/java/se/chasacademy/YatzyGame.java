package se.chasacademy;
//Spellogik(vems tur etc)
public class YatzyGame {
    private final DiceSet diceSet;
    private final ScoreCard scoreCard;

    public YatzyGame() {
        this.diceSet = new DiceSet(5);
        this.scoreCard = new ScoreCard();
    }

    public void play() {
    }

    private int[] rollNew(){
        diceSet.reset();
        diceSet.rollAll();
        return diceSet.getDiceValues();
    }
}
