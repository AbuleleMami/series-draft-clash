package draft.draft_clash;

import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;

public class userManager {
    private static final String FILE = "users.txt";
    private Map<String, String> users = new HashMap<>(); // username -> password
    private Map<String, Integer> highscores = new HashMap<>(); // username -> titles won

    public userManager() {
        loadUsers();
    }

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 3) {
                    users.put(parts[0], parts[1]);
                    highscores.put(parts[0], Integer.parseInt(parts[2]));
                }
            }
        } catch (IOException e) {
            // File not exist, ok
        }
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (String user : users.keySet()) {
                bw.write(user + ":" + users.get(user) + ":" + highscores.getOrDefault(user, 0) + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving users.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean signUp(String username, String password, String firstName, String lastName) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, password);
        highscores.put(username, 0);
        saveUsers();
        return true;
    }

    public boolean login(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public void updateHighscore(String username) {
        highscores.put(username, highscores.getOrDefault(username, 0) + 1);
        saveUsers();
    }

    public String getHighscores() {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(highscores.entrySet());
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        StringBuilder sb = new StringBuilder("Highscores (Titles Won):\n");
        for (int i = 0; i < Math.min(10, list.size()); i++) {
            sb.append((i + 1)).append(". ").append(list.get(i).getKey()).append(": ").append(list.get(i).getValue()).append("\n");
        }
        return sb.toString();
    }
}