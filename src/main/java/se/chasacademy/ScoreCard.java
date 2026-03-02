package se.chasacademy;

import java.util.Map;

//spara poäng logik
public class ScoreCard {
    private Map<String, Integer> scores;

    public ScoreCard(Map<String, Integer> scores) {
        this.scores = scores;
    }
}
