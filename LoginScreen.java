/** Login / Register menu. */
public class LoginScreen {

    /** Returns the logged-in username, or null if the user chose Exit. */
    public static String show() {
        while (true) {
            Input.title("QUIZ MASTER PRO - LOGIN");
            System.out.println("  1. Login");
            System.out.println("  2. Register");
            System.out.println("  0. Exit");
            int c = Input.choice("Choose: ", 0, 2);
            if (c == 0) return null;
            if (c == 1) {
                String user = login();
                if (user != null) return user;
            } else {
                register();
            }
        }
    }

    /** Returns username on success, null if user pressed Back. */
    private static String login() {
        Input.title("LOGIN  (type 0 to go back)");
        while (true) {
            String u = Input.line("Username: ").trim();
            if (u.equals("0")) return null;
            String p = Input.line("Password: ");
            if (p.equals("0")) return null;
            if (u.isEmpty() || p.isEmpty()) {
                System.out.println("  Both fields are required.");
                continue;
            }
            String err = UserStore.checkLogin(u, p);
            if (err == null) {
                System.out.println("  Login successful!");
                return u;
            }
            System.out.println("  " + err);
        }
    }

    private static void register() {
        Input.title("REGISTER  (type 0 to go back)");
        while (true) {
            String u = Input.line("Choose username: ").trim();
            if (u.equals("0")) return;
            String p = Input.line("Choose password: ");
            if (p.equals("0")) return;
            if (u.isEmpty() || p.isEmpty()) {
                System.out.println("  Both fields are required.");
                continue;
            }
            String err = UserStore.register(u, p);
            if (err == null) {
                System.out.println("  Registration successful! Please login.");
                return;
            }
            System.out.println("  " + err);
        }
    }
}