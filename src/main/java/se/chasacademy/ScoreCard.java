package se.chasacademy;

import java.util.HashMap;
import java.util.Map;

//spara poäng logik
public class ScoreCard {
    private Map<Category, Integer> scores;

    public ScoreCard() {
        scores = new HashMap<>();
    }

    public void registerScore(Category category, int score){
        if (scores.containsKey(category)){
            throw new IllegalStateException(category + " is already used");
        }
        scores.put(category, score);
    }

    public boolean isAvailable(Category category){
        return !scores.containsKey(category);
    }

    public int getTotalScore(){
        int total = 0;
        for (int score : scores.values()){
            total += score;
        }
        return total;
    }

    public Map<Category, Integer> getScores(){
        return scores;
    }

    public int getPointsFromNumberSection() {
        int total = 0;
        for (Category category : Category.values()){
            if(category.isNumberSection()){
                total += scores.getOrDefault(category, 0);
            }
        }
        return total;
    }

    public int getBonus(){
        return getPointsFromNumberSection() >= 63 ? 50 : 0;
    }
}