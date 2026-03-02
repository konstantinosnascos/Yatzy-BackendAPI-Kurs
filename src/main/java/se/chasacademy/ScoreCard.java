package se.chasacademy;

import java.util.Map;

//spara poäng logik
public class ScoreCard {
    private Map<String, Integer> scores;

    public ScoreCard(Map<String, Integer> scores) {
        this.scores = scores;
    }

    public void registerScore(){}

    public boolean isAvailable(String category){
        return !scores.containsKey(category);
    }

    public int getTotalScore(){
        return 0;
    }

    public Map<String, Integer> getScores(){return this.scores; }
}
