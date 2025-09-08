package draft.draft_clash;

import java.util.Random;
import javax.swing.JOptionPane;

public class Match {
    private Random random = new Random();

    public boolean simulate(Team userTeam, Team opponent) {
        int userSkill = userTeam.getTotalSkill() + userTeam.getTotalChemistry() / 2; // Chemistry bonus
        int oppSkill = opponent.getTotalSkill() + opponent.getTotalChemistry() / 2;

        int userGoals = random.nextInt(5) + (userSkill / 20); // Base + skill influence
        int oppGoals = random.nextInt(5) + (oppSkill / 20);

        String result = userTeam.getName() + " " + userGoals + " - " + oppGoals + " " + opponent.getName();
        JOptionPane.showMessageDialog(null, result);

        return userGoals > oppGoals;
    }
}