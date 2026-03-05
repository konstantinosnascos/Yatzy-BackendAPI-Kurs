package se.chasacademy;

import java.util.HashMap;
import java.util.Map;

//spara poäng logik
public class ScoreCard {
    private Map<Category, Integer> scores;
    private final Map<Category, int[]> diceUsed= new HashMap<>();

    public ScoreCard() {
        scores = new HashMap<>();
    }

    public void registerScore(Category category, int score, int[] dice) {
        scores.put(category, score);
        diceUsed.put(category, dice.clone());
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

    public int[] getDice(Category category){
        return diceUsed.getOrDefault(category, new int[0]);
    }

    public int getScore(Category category) {
        return scores.getOrDefault(category, 0);
    }
}