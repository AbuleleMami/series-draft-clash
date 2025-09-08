package draft.draft_clash;

import javax.swing.JOptionPane;

public class Draft_clash {

    public static void main(String[] args) {
        userManager userManager = new userManager();
        PlayerPool pool = new PlayerPool();
        String currentUser = null;

        while (true) {
            String[] options = {"Sign Up", "Login", "View Highscores", "Exit"};
            int choice = JOptionPane.showOptionDialog(null, "Welcome!", "Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

            if (choice == 0) { // Sign Up
                 String firstName = JOptionPane.showInputDialog("Enter first name:");
                  String lastName = JOptionPane.showInputDialog("Enter last name:");
                String username = JOptionPane.showInputDialog("Enter username:");
                if (username == null) continue;
                String password = JOptionPane.showInputDialog("Enter password:");
                if (password == null) continue;
                if (userManager.signUp(username, password,firstName,lastName)) {
                    JOptionPane.showMessageDialog(null, "Signed up successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Username taken.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (choice == 1) { // Login
                String username = JOptionPane.showInputDialog("Enter username:");
                if (username == null) continue;
                String password = JOptionPane.showInputDialog("Enter password:");
                if (password == null) continue;
                if (userManager.login(username, password)) {
                    currentUser = username;
                    JOptionPane.showMessageDialog(null, "Logged in!");

                    // Start draft
                    Team userTeam = new Team("Your Team (" + username + ")");
                    DraftManager draftManager = new DraftManager(pool, userTeam);
                    if (draftManager.startDraft()) {
                        // Start tournament only if draft succeeded
                        Tournament tournamentManager = new Tournament(pool, userTeam, currentUser);
                        tournamentManager.startTournament(userManager);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (choice == 2) { // Highscores
                JOptionPane.showMessageDialog(null, userManager.getHighscores());
            } else { // Exit
                break;
            }
        }
    }
}