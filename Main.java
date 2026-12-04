/** Entry point: Login -> Rules -> Dashboard -> (Quiz / History / Leaderboard). */
public class Main {
    public static void main(String[] args) {
        UserStore.ensureFiles();
        while (true) {
            String user = LoginScreen.show();
            if (user == null) break; // Exit
            if (RulesScreen.show(user)) {
                DashboardScreen.show(user);
            }
        }
        System.out.println("\nGoodbye!");
    }
}