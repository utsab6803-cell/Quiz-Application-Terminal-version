import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The quiz itself: 10 questions, 15 seconds each, one 50-50 lifeline. */
public class QuizScreen {
    public static final int SECONDS = 15;

    public static void run(String name, int categoryIndex) {
        List<QuestionBank.Question> qs = QuestionBank.get(categoryIndex);
        int total = qs.size();
        int correct = 0;
        boolean lifelineUsed = false;

        Input.title("QUIZ - " + QuestionBank.CATEGORIES[categoryIndex]);
        System.out.println("  Answer with 1-4.  5 = 50-50 lifeline (once).  Enter = skip.  0 = Back (quit quiz).");

        for (int i = 0; i < total; i++) {
            QuestionBank.Question q = qs.get(i);
            boolean[] hidden = new boolean[4];
            long deadline = System.currentTimeMillis() + SECONDS * 1000L;
            String given = "";

            drawQuestion(i, total, q, hidden, lifelineUsed);

            while (true) {
                long left = Math.max(0, (deadline - System.currentTimeMillis() + 999) / 1000);
                String in = Input.timed("Your answer [" + left + "s left]: ", deadline);
                if (in == null) {
                    System.out.println("\n  Time's up!");
                    break;
                }
                in = in.trim();

                if (in.equals("0")) {
                    String yn = Input.line("  Quit this quiz? Your progress will be lost. (y/n): ").trim();
                    if (yn.equalsIgnoreCase("y")) return;
                    continue;
                }
                if (in.equals("5")) {
                    if (lifelineUsed) {
                        System.out.println("  Lifeline already used.");
                    } else {
                        lifelineUsed = true;
                        applyFiftyFifty(q, hidden);
                        drawQuestion(i, total, q, hidden, lifelineUsed);
                    }
                    continue;
                }
                if (in.isEmpty()) break; // skipped
                if (in.matches("[1-4]") && !hidden[Integer.parseInt(in) - 1]) {
                    given = q.options[Integer.parseInt(in) - 1];
                    break;
                }
                System.out.println("  Invalid choice. Pick one of the shown options.");
            }
            if (given.equals(q.answer)) correct++;
        }

        ScoreScreen.show(name, correct * 10, correct, total);
    }

    private static void drawQuestion(int i, int total, QuestionBank.Question q, boolean[] hidden, boolean lifelineUsed) {
        System.out.println("\nQuestion " + (i + 1) + " of " + total);
        System.out.println("  " + q.text);
        for (int k = 0; k < 4; k++) {
            if (!hidden[k]) System.out.println("    " + (k + 1) + ". " + q.options[k]);
        }
        System.out.println(lifelineUsed ? "    (50-50 used)" : "    5. 50-50 lifeline");
        System.out.println("    0. Back");
    }

    /** Hide two wrong options. */
    private static void applyFiftyFifty(QuestionBank.Question q, boolean[] hidden) {
        List<Integer> wrong = new ArrayList<>();
        for (int k = 0; k < 4; k++) if (!q.options[k].equals(q.answer)) wrong.add(k);
        Collections.shuffle(wrong);
        hidden[wrong.get(0)] = true;
        hidden[wrong.get(1)] = true;
    }
}