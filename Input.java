import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/** Keyboard input helper. Supports normal prompts and prompts with a deadline (for the quiz timer). */
public class Input {
    private static final String EOF = new String("<<EOF>>");
    private static final BlockingQueue<String> queue = new LinkedBlockingQueue<>();

    static {
        Thread reader = new Thread(() -> {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
                String line;
                while ((line = br.readLine()) != null) queue.put(line);
            } catch (Exception ignored) {
            }
            queue.add(EOF);
        });
        reader.setDaemon(true);
        reader.start();
    }

    private static String checkEof(String s) {
        if (s == EOF) {
            System.out.println("\nInput closed. Goodbye!");
            System.exit(0);
        }
        return s;
    }

    /** Ask for a line of text. */
    public static String line(String prompt) {
        System.out.print(prompt);
        System.out.flush();
        try {
            return checkEof(queue.take());
        } catch (InterruptedException e) {
            return "";
        }
    }

    /** Ask for a line before the deadline (System.currentTimeMillis). Returns null if time ran out. */
    public static String timed(String prompt, long deadlineMillis) {
        long left = deadlineMillis - System.currentTimeMillis();
        if (left <= 0) return null;
        System.out.print(prompt);
        System.out.flush();
        try {
            String s = queue.poll(left, TimeUnit.MILLISECONDS);
            if (s == null) {
                queue.clear(); // drop anything half-typed after the timeout
                return null;
            }
            return checkEof(s);
        } catch (InterruptedException e) {
            return null;
        }
    }

    /** Ask until the user enters a whole number between min and max (inclusive). */
    public static int choice(String prompt, int min, int max) {
        while (true) {
            String s = line(prompt).trim();
            try {
                int v = Integer.parseInt(s);
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("  Invalid choice. Please enter a number from " + min + " to " + max + ".");
        }
    }

    public static void title(String text) {
        String bar = "========================================";
        System.out.println("\n" + bar);
        System.out.println("  " + text);
        System.out.println(bar);
    }
}