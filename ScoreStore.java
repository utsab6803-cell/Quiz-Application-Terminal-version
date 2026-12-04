import java.io.*;
import java.util.ArrayList;
import java.util.List;

/** Score history (data/score_history.txt) and top-10 leaderboard (data/leaderboard.txt). Format: name,score */
public class ScoreStore {
    static final String HISTORY = "data/score_history.txt";
    static final String BOARD = "data/leaderboard.txt";

    public static void save(String name, int score) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(HISTORY, true))) {
            w.write(name + "," + score);
            w.newLine();
        } catch (IOException e) {
            System.out.println("Could not save score history: " + e.getMessage());
        }
        updateLeaderboard(name, score);
    }

    /** Scores of one user (case-insensitive), oldest first. */
    public static List<Integer> history(String name) {
        List<Integer> out = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(HISTORY))) {
            String line;
            while ((line = r.readLine()) != null) {
                int i = line.lastIndexOf(',');
                if (i < 0) continue;
                if (line.substring(0, i).equalsIgnoreCase(name)) {
                    try {
                        out.add(Integer.parseInt(line.substring(i + 1).trim()));
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        } catch (IOException ignored) {
        }
        return out;
    }

    /** Each entry is {name, score}, best first. */
    public static List<String[]> leaderboard() {
        List<String[]> entries = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(BOARD))) {
            String line;
            while ((line = r.readLine()) != null) {
                int i = line.lastIndexOf(',');
                if (i < 0) continue;
                String score = line.substring(i + 1).trim();
                try {
                    Integer.parseInt(score);
                } catch (NumberFormatException e) {
                    continue;
                }
                entries.add(new String[]{line.substring(0, i), score});
            }
        } catch (IOException ignored) {
        }
        return entries;
    }

    private static void updateLeaderboard(String name, int score) {
        List<String[]> entries = leaderboard();
        entries.add(new String[]{name, String.valueOf(score)});
        entries.sort((a, b) -> Integer.compare(Integer.parseInt(b[1]), Integer.parseInt(a[1])));
        if (entries.size() > 10) entries = entries.subList(0, 10);
        try (BufferedWriter w = new BufferedWriter(new FileWriter(BOARD))) {
            for (String[] e : entries) {
                w.write(e[0] + "," + e[1]);
                w.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not update leaderboard: " + e.getMessage());
        }
    }
}