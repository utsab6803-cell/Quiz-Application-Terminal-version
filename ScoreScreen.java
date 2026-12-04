/** Result page. Saves the score, then goes back to the dashboard. */
public class ScoreScreen {

    public static void show(String name, int score, int correct, int total) {
        ScoreStore.save(name, score);
        Input.title("RESULT");
        System.out.println("  Thank you " + name + " for playing Quiz Master Pro");
        System.out.println("  Correct answers: " + correct + " / " + total);
        System.out.println("  Your score is " + score);
        System.out.println("\n  0. Back to Dashboard");
        Input.choice("Choose: ", 0, 0);
    }
}