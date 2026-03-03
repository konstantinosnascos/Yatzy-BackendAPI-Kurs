package se.chasacademy;

import java.util.HashMap;
import java.util.Map;

//spara poäng logik
public class ScoreCard {
    private Map<String, Integer> scores;

    public ScoreCard() {
        scores = new HashMap<>();
    }

    public void registerScore(String category, int score){
        if (scores.containsKey(category)){
            throw new IllegalStateException(category + " is already used");
        }
        scores.put(category, score);
    }

    public boolean isAvailable(String category){
        return !scores.containsKey(category);
    }

    public int getTotalScore(){
        int total = 0;
        for (int score : scores.values()){
            total += score;
        }
        return total;
    }

    public Map<String, Integer> getScores(){
        return scores;
    }
}
