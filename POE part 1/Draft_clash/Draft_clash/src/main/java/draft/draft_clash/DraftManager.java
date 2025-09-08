package draft.draft_clash;

import java.util.*;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;

public class DraftManager {

    private PlayerPool playerPool;
    private Team userTeam;
    private Random random = new Random();
    private List<String> userPositions;
    private String chosenFormation;

    public DraftManager(PlayerPool playerPool, Team userTeam) {
        this.playerPool = playerPool;
        this.userTeam = userTeam;
    }

    public boolean startDraft() {
        JOptionPane.showMessageDialog(null, "=== Football Draft Knockout Simulator ===");

        // Formation selection
        List<String> formationList = Arrays.asList("4-4-2", "4-3-3", "3-4-3", "3-5-2", "5-3-2");
        Collections.shuffle(formationList);
        String[] formations = formationList.toArray(new String[0]);
        chosenFormation = (String) JOptionPane.showInputDialog(null, "Select your formation:", "Formation Selection",
                JOptionPane.QUESTION_MESSAGE, null, formations, formations[0]);

        if (chosenFormation == null) {
            JOptionPane.showMessageDialog(null, "Formation selection cancelled. Returning to menu.", "Error", JOptionPane.ERROR_MESSAGE);
            return false; // Signal to caller that draft was aborted
        }

        JOptionPane.showMessageDialog(null, "You have chosen the " + chosenFormation + " formation.");
        userPositions = getPositionsForFormation(chosenFormation);

        // Captain selection
        if (!selectCaptain()) {
            JOptionPane.showMessageDialog(null, "Captain selection failed. Returning to menu.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Draft categories
        draftCategory("Main Squad", userPositions.size());
        draftCategory("Reserves", 7);
        draftCategory("Substitutes", 3);

        userTeam.printTeam();
        return true;
    }

    private boolean selectCaptain() {
        List<Player> gks = playerPool.getPlayers().stream().filter(p -> p.getPosition().equals("Goalkeeper")).collect(Collectors.toList());
        List<Player> defs = playerPool.getPlayers().stream().filter(p -> p.getPosition().equals("Defender")).collect(Collectors.toList());
        List<Player> mids = playerPool.getPlayers().stream().filter(p -> p.getPosition().equals("Midfielder")).collect(Collectors.toList());
        List<Player> fwds = playerPool.getPlayers().stream().filter(p -> p.getPosition().equals("Forward")).collect(Collectors.toList());

        if (gks.isEmpty() || defs.isEmpty() || mids.isEmpty() || fwds.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Not enough players for captain selection.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        Player gkCandidate = gks.get(random.nextInt(gks.size()));
        Player defCandidate = defs.get(random.nextInt(defs.size()));
        Player midCandidate = mids.get(random.nextInt(mids.size()));
        Player fwdCandidate = fwds.get(random.nextInt(fwds.size()));

        String[] options = {
                gkCandidate + " (Rating: " + gkCandidate.getCardRating() + ")",
                defCandidate + " (Rating: " + defCandidate.getCardRating() + ")",
                midCandidate + " (Rating: " + midCandidate.getCardRating() + ")",
                fwdCandidate + " (Rating: " + fwdCandidate.getCardRating() + ")"
        };

        String selected = (String) JOptionPane.showInputDialog(null, "Select your captain:", "Captain Selection",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (selected == null) {
            return false;
        }

        Player captain = null;
        if (selected.equals(options[0])) captain = gkCandidate;
        else if (selected.equals(options[1])) captain = defCandidate;
        else if (selected.equals(options[2])) captain = midCandidate;
        else if (selected.equals(options[3])) captain = fwdCandidate;

        String capType = captain.getPosition();
        String assignedSlot = "";
        switch (capType) {
            case "Goalkeeper":
                assignedSlot = "Goalkeeper";
                break;
            case "Defender":
                assignedSlot = userPositions.stream().filter(s -> s.contains("Centre Back 1")).findFirst().orElse("Centre Back 1");
                break;
            case "Midfielder":
                assignedSlot = userPositions.stream().filter(s -> s.contains("Centre Midfielder 1")).findFirst().orElse("Centre Midfielder 1");
                break;
            case "Forward":
                assignedSlot = userPositions.stream().filter(s -> s.contains("Striker 1")).findFirst().orElse("Striker 1");
                break;
        }

        if (!userPositions.contains(assignedSlot)) {
            assignedSlot = userPositions.stream().filter(s -> getRequiredType(s).equals(capType)).findFirst().orElse(null);
        }

        if (assignedSlot != null) {
            userTeam.addPlayer(assignedSlot, captain);
            userPositions.remove(assignedSlot);
            JOptionPane.showMessageDialog(null, "Captain selected: " + captain + "\nAssigned to: " + assignedSlot);
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "No suitable position for captain.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private void draftCategory(String categoryName, int count) {
        JOptionPane.showMessageDialog(null, "Drafting " + categoryName + " (" + count + " players)...");

        for (int i = 0; i < count; i++) {
            userDraft(i, categoryName);
        }
    }

  private void userDraft(int index, String category) {
    while (true) {
        try {
            if (category.equals("Main Squad")) {
                String posMessage = "Select position:\n";
                if (userPositions == null || userPositions.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No positions available. Draft aborted.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                for (int j = 0; j < userPositions.size(); j++) {
                    posMessage += (j + 1) + ". " + userPositions.get(j) + "\n";
                }
                String posInput = JOptionPane.showInputDialog(posMessage);
                if (posInput == null || posInput.trim().isEmpty()) continue;
                int posIdx = Integer.parseInt(posInput.trim()) - 1;
                if (posIdx < 0 || posIdx >= userPositions.size()) {
                    JOptionPane.showMessageDialog(null, "Invalid position number. Enter a number between 1 and " + userPositions.size() + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                String selectedPos = userPositions.get(posIdx);
                JOptionPane.showMessageDialog(null, "Selected position: " + selectedPos);

                String reqType = getRequiredType(selectedPos);
                JOptionPane.showMessageDialog(null, "Required type: " + reqType);
                if (reqType.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Required type is empty for this position. Skipping.", "Warning", JOptionPane.WARNING_MESSAGE);
                    userPositions.remove(selectedPos);
                    continue;
                }

                List<Player> options = playerPool.getRandomOptions(reqType, 5);
                JOptionPane.showMessageDialog(null, "Options retrieved, size: " + options.size());

                if (options.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No players available for " + reqType + ". Try another position.", "Error", JOptionPane.ERROR_MESSAGE);
                    userPositions.remove(selectedPos);
                    continue;
                }

                String playerMessage = "Choose a player for " + selectedPos + ":\n" + playerPool.getOptionsString(options);
                String playerInput = JOptionPane.showInputDialog(playerMessage);
                if (playerInput == null || playerInput.trim().isEmpty()) continue;
                int playerIdx = Integer.parseInt(playerInput.trim()) - 1;
                if (playerIdx < 0 || playerIdx >= options.size()) {
                    JOptionPane.showMessageDialog(null, "Invalid player number. Enter a number between 1 and " + options.size() + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                Player chosen = options.get(playerIdx);

                userTeam.addPlayer(selectedPos, chosen);
                userPositions.remove(selectedPos);
                JOptionPane.showMessageDialog(null, "Selected: " + chosen + " for " + selectedPos);
                break;
            } else {
                List<Player> allOptions = new ArrayList<>();
                allOptions.addAll(playerPool.getRandomOptions("Goalkeeper", 1));
                allOptions.addAll(playerPool.getRandomOptions("Defender", 1));
                allOptions.addAll(playerPool.getRandomOptions("Midfielder", 1));
                allOptions.addAll(playerPool.getRandomOptions("Forward", 2));
                Collections.shuffle(allOptions);

                int optionSize = Math.min(5, allOptions.size());
                if (optionSize == 0) {
                    JOptionPane.showMessageDialog(null, "No players available for " + category + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String playerMessage = "Choose a player for " + category + " #" + (index + 1) + ":\n" + playerPool.getOptionsString(allOptions.subList(0, optionSize));
                String playerInput = JOptionPane.showInputDialog(playerMessage);
                if (playerInput == null || playerInput.trim().isEmpty()) continue;
                int playerIdx = Integer.parseInt(playerInput.trim()) - 1;
                if (playerIdx < 0 || playerIdx >= optionSize) {
                    JOptionPane.showMessageDialog(null, "Invalid player number. Enter a number between 1 and " + optionSize + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                Player chosen = allOptions.get(playerIdx);

                if (category.equals("Reserves")) {
                    userTeam.addReserve(index, chosen);
                } else {
                    userTeam.addSub(index, chosen);
                }
                JOptionPane.showMessageDialog(null, "Selected: " + chosen);
                break;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Selection out of range. Check the list and try again.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Null pointer exception occurred: " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
  
 
    public void autoDraftForAI(Team aiTeam) {
        String aiFormation = new ArrayList<>(Arrays.asList("4-4-2", "4-3-3", "3-4-3", "3-5-2", "5-3-2")).get(random.nextInt(5));
        List<String> aiPositions = getPositionsForFormation(aiFormation);

        // AI Captain
        String capType = new String[]{"Goalkeeper", "Defender", "Midfielder", "Forward"}[random.nextInt(4)];
        List<Player> capOptions = playerPool.getRandomOptions(capType, 1);
        if (!capOptions.isEmpty()) {
            Player captain = capOptions.get(0);
            String assignedSlot = aiPositions.stream().filter(s -> getRequiredType(s).equals(capType)).findFirst().orElse(null);
            if (assignedSlot != null) {
                aiTeam.addPlayer(assignedSlot, captain);
                aiPositions.remove(assignedSlot);
            }
        }

        // Draft main squad
        for (String pos : aiPositions) {
            String reqType = getRequiredType(pos);
            List<Player> options = playerPool.getRandomOptions(reqType, 5);
            if (!options.isEmpty()) {
                Player chosen = options.get(random.nextInt(options.size()));
                aiTeam.addPlayer(pos, chosen);
            }
        }

        // Reserves and subs
        for (int i = 0; i < 7; i++) {
            List<Player> options = playerPool.getRandomOptions("", 5);
            if (!options.isEmpty()) aiTeam.addReserve(i, options.get(random.nextInt(options.size())));
        }
        for (int i = 0; i < 3; i++) {
            List<Player> options = playerPool.getRandomOptions("", 5);
            if (!options.isEmpty()) aiTeam.addSub(i, options.get(random.nextInt(options.size())));
        }
    }

    private String getRequiredType(String slot) {
        if (slot.contains("Goalkeeper")) return "Goalkeeper";
        if (slot.contains("Back") || slot.contains("Defender")) return "Defender";
        if (slot.contains("Midfielder")) return "Midfielder";
        if (slot.contains("Striker") || slot.contains("Forward") || slot.contains("Winger")) return "Forward";
        return "";
    }

    private List<String> getPositionsForFormation(String formation) {
        List<String> positions = new ArrayList<>();
        switch (formation) {
            case "4-4-2":
                positions.addAll(Arrays.asList("Goalkeeper", "Left Back", "Centre Back 1", "Centre Back 2", "Right Back",
                        "Left Midfielder", "Centre Midfielder 1", "Centre Midfielder 2", "Right Midfielder", "Striker 1", "Striker 2"));
                break;
            case "4-3-3":
                positions.addAll(Arrays.asList("Goalkeeper", "Left Back", "Centre Back 1", "Centre Back 2", "Right Back",
                        "Centre Midfielder 1", "Centre Midfielder 2", "Centre Midfielder 3", "Left Winger", "Striker", "Right Winger"));
                break;
            case "3-4-3":
                positions.addAll(Arrays.asList("Goalkeeper", "Left Centre Back", "Centre Back", "Right Centre Back",
                        "Left Midfielder", "Centre Midfielder 1", "Centre Midfielder 2", "Right Midfielder", "Left Winger", "Striker", "Right Winger"));
                break;
            case "3-5-2":
                positions.addAll(Arrays.asList("Goalkeeper", "Left Centre Back", "Centre Back", "Right Centre Back",
                        "Left Midfielder", "Centre Midfielder 1", "Centre Midfielder 2", "Centre Midfielder 3", "Right Midfielder", "Striker 1", "Striker 2"));
                break;
            case "5-3-2":
                positions.addAll(Arrays.asList("Goalkeeper", "Left Wing Back", "Left Centre Back", "Centre Back", "Right Centre Back", "Right Wing Back",
                        "Centre Midfielder 1", "Centre Midfielder 2", "Centre Midfielder 3", "Striker 1", "Striker 2"));
                break;
            default:
                throw new IllegalArgumentException("Unknown formation: " + formation);
        }
        return positions;
    }
    // Add getters for testing
    public List<String> getUserPositions() {
        return userPositions != null ? new ArrayList<>(userPositions) : new ArrayList<>(); // Return copy
    }

    public Team getUserTeam() {
        return userTeam; // Return reference (or copy if needed)
    }

    public String getChosenFormation() {
        return chosenFormation;
    }

    public void setChosenFormation(String formation) {
        this.chosenFormation = formation;
    }
}