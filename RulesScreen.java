/** Rules page shown after login. */
public class RulesScreen {

    /** Returns true to continue to the dashboard, false to go Back to login. */
    public static boolean show(String name) {
        Input.title("Welcome " + name + " to Quiz Master Pro");
        System.out.println("  1. Answer all questions sincerely.");
        System.out.println("  2. All questions are compulsory.");
        System.out.println("  3. Don't panic if others are answering faster.");
        System.out.println("  4. The quiz is timed per question (" + QuizScreen.SECONDS + " seconds).");
        System.out.println("  5. Best of luck!");
        System.out.println();
        System.out.println("  1. Next");
        System.out.println("  0. Back");
        return Input.choice("Choose: ", 0, 1) == 1;
    }
}