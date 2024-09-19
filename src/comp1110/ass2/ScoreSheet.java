package  comp1110.ass2;
import java.util.HashMap;
import java.util.Map;


public class ScoreSheet {
    private Map<String, Integer> playerScores;

    public ScoreSheet() {
        playerScores = new HashMap<>();
    }

    public void addPlayer(String playerName) {
        playerScores.put(playerName, 0);
    }

    public void updateScore(String playerName, int points) {
        if (playerScores.containsKey(playerName)) {
            int newScore = playerScores.get(playerName) + points;
            playerScores.put(playerName, newScore);
        }
    }

    public int getScore(String playerName) {
        return playerScores.getOrDefault(playerName, 0);
    }

    public boolean hasWinner() {
        return playerScores.values().stream().anyMatch(score -> score >= 12);
    }

    public String getWinner() {
        return playerScores.entrySet().stream()
                .filter(entry -> entry.getValue() >= 12)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }
}