import java.util.List;

/** Main menu after login: start quiz, history, leaderboard, logout. */
public class DashboardScreen {

    public static void show(String name) {
        while (true) {
            Input.title("DASHBOARD - Welcome, " + name);
            System.out.println("  1. Start Quiz");
            System.out.println("  2. View Score History");
            System.out.println("  3. Leaderboard");
            System.out.println("  0. Logout");
            int c = Input.choice("Choose: ", 0, 3);
            if (c == 0) return;
            if (c == 1) startQuiz(name);
            else if (c == 2) showHistory(name);
            else showLeaderboard();
        }
    }

    private static void startQuiz(String name) {
        Input.title("SELECT CATEGORY");
        for (int i = 0; i < QuestionBank.CATEGORIES.length; i++) {
            System.out.println("  " + (i + 1) + ". " + QuestionBank.CATEGORIES[i]);
        }
        System.out.println("  0. Back");
        int c = Input.choice("Choose: ", 0, QuestionBank.CATEGORIES.length);
        if (c == 0) return;
        QuizScreen.run(name, c - 1);
    }

    private static void showHistory(String name) {
        Input.title("SCORE HISTORY - " + name);
        List<Integer> h = ScoreStore.history(name);
        if (h.isEmpty()) {
            System.out.println("  No attempts yet.");
        } else {
            for (int i = 0; i < h.size(); i++) {
                System.out.println("  Attempt " + (i + 1) + ": " + h.get(i) + " points");
            }
        }
        System.out.println("\n  0. Back");
        Input.choice("Choose: ", 0, 0);
    }

    private static void showLeaderboard() {
        Input.title("LEADERBOARD - Top 10");
        List<String[]> board = ScoreStore.leaderboard();
        if (board.isEmpty()) {
            System.out.println("  No scores yet.");
        } else {
            for (int i = 0; i < board.size(); i++) {
                System.out.printf("  %2d. %-20s %s points%n", i + 1, board.get(i)[0], board.get(i)[1]);
            }
        }
        System.out.println("\n  0. Back");
        Input.choice("Choose: ", 0, 0);
    }
}