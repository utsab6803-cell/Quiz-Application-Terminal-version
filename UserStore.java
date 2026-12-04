import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/** Reads and writes data/users.txt (format: username,sha256hash). */
public class UserStore {
    static final String FILE = "data/users.txt";

    public static void ensureFiles() {
        try {
            new File("data").mkdirs();
            for (String p : new String[]{FILE, ScoreStore.HISTORY, ScoreStore.BOARD}) {
                File f = new File(p);
                if (!f.exists()) f.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Could not create data files: " + e.getMessage());
        }
    }

    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : h) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /** Returns null if OK, otherwise an error message. */
    public static String checkLogin(String username, String password) {
        try (BufferedReader r = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 2 && p[0].equals(username)) {
                    return p[1].equals(hash(password)) ? null : "Incorrect password.";
                }
            }
            return "Username not found.";
        } catch (IOException e) {
            return "No users found. Please register first.";
        }
    }

    /** Returns null if OK, otherwise an error message. */
    public static String register(String username, String password) {
        if (username.contains(",")) return "Username cannot contain a comma.";
        if (username.equals("0")) return "Username cannot be 0.";
        try (BufferedReader r = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.split(",")[0].equals(username)) return "Username already exists.";
            }
        } catch (IOException ignored) {
        }
        try (BufferedWriter w = new BufferedWriter(new FileWriter(FILE, true))) {
            w.write(username + "," + hash(password));
            w.newLine();
            return null;
        } catch (IOException e) {
            return "Could not save user: " + e.getMessage();
        }
    }
}