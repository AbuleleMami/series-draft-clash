package draft.draft_clash;

import java.util.Arrays;
import java.util.List;
import javax.swing.JOptionPane;

public class Tournament {
    private PlayerPool playerPool;
    private Team userTeam;
    private Match match;
    private String currentUser;

    public Tournament(PlayerPool playerPool, Team userTeam, String currentUser) {
        this.playerPool = playerPool;
        this.userTeam = userTeam;
        this.match = new Match();
        this.currentUser = currentUser;
    }

    public void startTournament(userManager userManager) {
        List<String> rounds = Arrays.asList("Round of 16", "Quarterfinal", "Semifinal", "Final");
        for (String round : rounds) {
            JOptionPane.showMessageDialog(null, "Starting " + round + "...");

            // Generate new AI opponent
            Team opponent = new Team("AI Opponent");
            DraftManager aiDraft = new DraftManager(playerPool, opponent);
            aiDraft.autoDraftForAI(opponent);

            boolean win = match.simulate(userTeam, opponent);
            if (!win) {
                JOptionPane.showMessageDialog(null, "You lost in the " + round + ". Tournament over.");
                return;
            }

            String view = JOptionPane.showInputDialog("You won! View opponent team? (yes/no)");
            if ("yes".equalsIgnoreCase(view)) {
                opponent.printTeam();
            }
        }

        JOptionPane.showMessageDialog(null, "Congratulations! You are the champion!");
        userManager.updateHighscore(currentUser);
    }
}