package draft.draft_clash;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

public class Team {

    private Map<String, Player> mainSquad = new HashMap<>();
    private Player[] reserves = new Player[7];
    private Player[] subs = new Player[3];
    private String name;

    public Team(String name) {
        this.name = name;
    }

    public void addPlayer(String position, Player player) {
        mainSquad.put(position, player);
    }

    public void addReserve(int index, Player player) {
        reserves[index] = player;
    }

    public void addSub(int index, Player player) {
        subs[index] = player;
    }

    public int getTotalSkill() {
        int total = 0;
        for (Player p : mainSquad.values()) {
            if (p != null) total += p.getSkill();
        }
        return total;
    }

    public int getTotalChemistry() {
        int chem = 0;
        List<Player> squadList = new ArrayList<>(mainSquad.values());
        for (int i = 0; i < squadList.size(); i++) {
            for (int j = i + 1; j < squadList.size(); j++) {
                Player p1 = squadList.get(i);
                Player p2 = squadList.get(j);
                if (p1.getNationality().equals(p2.getNationality())) chem += 2;
                if (p1.getPlayerLeague().equals(p2.getPlayerLeague())) chem += 1;
            }
        }
        return Math.min(chem, 100); // Cap at 100
    }

    public String getName() {
        return name;
    }

    public void printTeam() {
        StringBuilder sb = new StringBuilder();
        sb.append("Team: ").append(name).append("\nTotal Chemistry: ").append(getTotalChemistry()).append("\n\n");

        sb.append("Main Squad:\n");
        for (Map.Entry<String, Player> entry : mainSquad.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue() != null ? entry.getValue() : "Empty").append("\n");
        }

        sb.append("\nReserves:\n");
        for (int i = 0; i < reserves.length; i++) {
            sb.append(" ").append(i + 1).append(". ").append(reserves[i] != null ? reserves[i] : "Empty").append("\n");
        }

        sb.append("\nSubstitutes:\n");
        for (int i = 0; i < subs.length; i++) {
            sb.append(" ").append(i + 1).append(". ").append(subs[i] != null ? subs[i] : "Empty").append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Team Details", JOptionPane.INFORMATION_MESSAGE);
    }
}