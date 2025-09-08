package draft.draft_clash;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class PlayerPool {

    private List<Player> players = new ArrayList<>();

    public PlayerPool() {
        initializePlayers();
    }

    private void initializePlayers() {
        // Expanded list - ~100 players (real names, varied ratings)
        // Goalkeepers (~20)
        players.add(new Goalkeeper("Alisson Becker", 90, "Brazil", "Premier League", 88));
        players.add(new Goalkeeper("Jan Oblak", 91, "Slovenia", "La Liga", 90));
        players.add(new Goalkeeper("Ederson", 89, "Brazil", "Premier League", 87));
        players.add(new Goalkeeper("Thibaut Courtois", 90, "Belgium", "La Liga", 89));
        players.add(new Goalkeeper("Manuel Neuer", 88, "Germany", "Bundesliga", 86));
        players.add(new Goalkeeper("David de Gea", 85, "Spain", "Premier League", 84));
        players.add(new Goalkeeper("Keylor Navas", 86, "Costa Rica", "Ligue 1", 85));
        players.add(new Goalkeeper("Gianluigi Donnarumma", 89, "Italy", "Ligue 1", 88));
        players.add(new Goalkeeper("Mike Maignan", 87, "France", "Serie A", 86));
        players.add(new Goalkeeper("Emiliano Martinez", 85, "Argentina", "Premier League", 84));
        players.add(new Goalkeeper("Wojciech Szczesny", 84, "Poland", "Serie A", 83));
        players.add(new Goalkeeper("Yann Sommer", 85, "Switzerland", "Serie A", 84));
        players.add(new Goalkeeper("Peter Gulacsi", 84, "Hungary", "Bundesliga", 83));
        players.add(new Goalkeeper("Koen Casteels", 84, "Belgium", "Bundesliga", 83));
        players.add(new Goalkeeper("Unai Simon", 84, "Spain", "La Liga", 83));
        players.add(new Goalkeeper("Aaron Ramsdale", 82, "England", "Premier League", 81));
        players.add(new Goalkeeper("Jordan Pickford", 82, "England", "Premier League", 81));
        players.add(new Goalkeeper("Andre Onana", 85, "Cameroon", "Premier League", 84));
        players.add(new Goalkeeper("Gregor Kobel", 85, "Switzerland", "Bundesliga", 84));
        players.add(new Goalkeeper("Nick Pope", 83, "England", "Premier League", 82));

        // Defenders (~30)
        players.add(new Defender("Virgil van Dijk", 89, "Netherlands", "Premier League", 87));
        players.add(new Defender("Sergio Ramos", 88, "Spain", "Ligue 1", 85));
        players.add(new Defender("Trent Alexander-Arnold", 85, "England", "Premier League", 83));
        players.add(new Defender("Andrew Robertson", 86, "Scotland", "Premier League", 84));
        players.add(new Defender("Ruben Dias", 88, "Portugal", "Premier League", 86));
        players.add(new Defender("Marquinhos", 87, "Brazil", "Ligue 1", 85));
        players.add(new Defender("Kyle Walker", 85, "England", "Premier League", 83));
        players.add(new Defender("Aymeric Laporte", 86, "Spain", "Premier League", 84));
        players.add(new Defender("Raphael Varane", 85, "France", "Premier League", 83));
        players.add(new Defender("Kalidou Koulibaly", 86, "Senegal", "Serie A", 84));
        players.add(new Defender("Antonio Rudiger", 85, "Germany", "La Liga", 83));
        players.add(new Defender("David Alaba", 86, "Austria", "La Liga", 84));
        players.add(new Defender("John Stones", 84, "England", "Premier League", 82));
        players.add(new Defender("Milan Skriniar", 85, "Slovakia", "Ligue 1", 83));
        players.add(new Defender("Matthijs de Ligt", 86, "Netherlands", "Bundesliga", 84));
        players.add(new Defender("Eder Militao", 85, "Brazil", "La Liga", 83));
        players.add(new Defender("Achraf Hakimi", 85, "Morocco", "Ligue 1", 83));
        players.add(new Defender("Joao Cancelo", 86, "Portugal", "Premier League", 84));
        players.add(new Defender("Alphonso Davies", 84, "Canada", "Bundesliga", 82));
        players.add(new Defender("Ferland Mendy", 83, "France", "La Liga", 81));
        players.add(new Defender("Ben White", 82, "England", "Premier League", 80));
        players.add(new Defender("Cristian Romero", 84, "Argentina", "Premier League", 82));
        players.add(new Defender("Dayot Upamecano", 84, "France", "Bundesliga", 82));
        players.add(new Defender("William Saliba", 85, "France", "Premier League", 83));
        players.add(new Defender("Josko Gvardiol", 84, "Croatia", "Premier League", 82));
        players.add(new Defender("Kim Min-jae", 84, "South Korea", "Bundesliga", 82));
        players.add(new Defender("Lucas Hernandez", 83, "France", "Ligue 1", 81));
        players.add(new Defender("Theo Hernandez", 86, "France", "Serie A", 84));
        players.add(new Defender("Reece James", 84, "England", "Premier League", 82));
        players.add(new Defender("Dani Carvajal", 83, "Spain", "La Liga", 81));

        // Midfielders (~30)
        players.add(new Midfielder("Kevin De Bruyne", 91, "Belgium", "Premier League", 90));
        players.add(new Midfielder("Luka Modric", 87, "Croatia", "La Liga", 85));
        players.add(new Midfielder("N'Golo Kante", 88, "France", "Premier League", 86));
        players.add(new Midfielder("Casemiro", 87, "Brazil", "Premier League", 85));
        players.add(new Midfielder("Toni Kroos", 86, "Germany", "La Liga", 84));
        players.add(new Midfielder("Bruno Fernandes", 88, "Portugal", "Premier League", 86));
        players.add(new Midfielder("Bernardo Silva", 87, "Portugal", "Premier League", 85));
        players.add(new Midfielder("Joshua Kimmich", 89, "Germany", "Bundesliga", 87));
        players.add(new Midfielder("Paul Pogba", 85, "France", "Serie A", 83));
        players.add(new Midfielder("Rodri", 87, "Spain", "Premier League", 85));
        players.add(new Midfielder("Frenkie de Jong", 86, "Netherlands", "La Liga", 84));
        players.add(new Midfielder("Pedri", 85, "Spain", "La Liga", 83));
        players.add(new Midfielder("Fabinho", 84, "Brazil", "Premier League", 82));
        players.add(new Midfielder("Sergio Busquets", 83, "Spain", "MLS", 81));
        players.add(new Midfielder("Ilkay Gundogan", 85, "Germany", "La Liga", 83));
        players.add(new Midfielder("Marco Verratti", 86, "Italy", "Ligue 1", 84));
        players.add(new Midfielder("Thiago Alcantara", 84, "Spain", "Premier League", 82));
        players.add(new Midfielder("Leon Goretzka", 85, "Germany", "Bundesliga", 83));
        players.add(new Midfielder("Nicolò Barella", 85, "Italy", "Serie A", 83));
        players.add(new Midfielder("Sandro Tonali", 84, "Italy", "Serie A", 82));
        players.add(new Midfielder("Declan Rice", 86, "England", "Premier League", 84));
        players.add(new Midfielder("Jude Bellingham", 88, "England", "La Liga", 86));
        players.add(new Midfielder("Federico Valverde", 86, "Uruguay", "La Liga", 84));
        players.add(new Midfielder("Enzo Fernandez", 84, "Argentina", "Premier League", 82));
        players.add(new Midfielder("Aurelien Tchouameni", 85, "France", "La Liga", 83));
        players.add(new Midfielder("Eduardo Camavinga", 84, "France", "La Liga", 82));
        players.add(new Midfielder("Mason Mount", 82, "England", "Premier League", 80));
        players.add(new Midfielder("Christian Eriksen", 83, "Denmark", "Premier League", 81));
        players.add(new Midfielder("Thomas Partey", 84, "Ghana", "Premier League", 82));
        players.add(new Midfielder("Gavi", 83, "Spain", "La Liga", 81));

        // Forwards (~20)
        players.add(new Forward("Lionel Messi", 93, "Argentina", "La Liga", 92));
        players.add(new Forward("Cristiano Ronaldo", 92, "Portugal", "Serie A", 90));
        players.add(new Forward("Kylian Mbappe", 91, "France", "Ligue 1", 89));
        players.add(new Forward("Erling Haaland", 90, "Norway", "Premier League", 88));
        players.add(new Forward("Mohamed Salah", 90, "Egypt", "Premier League", 88));
        players.add(new Forward("Robert Lewandowski", 91, "Poland", "La Liga", 89));
        players.add(new Forward("Harry Kane", 89, "England", "Bundesliga", 87));
        players.add(new Forward("Karim Benzema", 89, "France", "La Liga", 87));
        players.add(new Forward("Neymar Jr", 88, "Brazil", "Ligue 1", 86));
        players.add(new Forward("Vinicius Junior", 87, "Brazil", "La Liga", 85));
        players.add(new Forward("Son Heung-min", 88, "South Korea", "Premier League", 86));
        players.add(new Forward("Sadio Mane", 87, "Senegal", "Bundesliga", 85));
        players.add(new Forward("Luis Suarez", 84, "Uruguay", "La Liga", 82));
        players.add(new Forward("Antoine Griezmann", 85, "France", "La Liga", 83));
        players.add(new Forward("Raheem Sterling", 84, "England", "Premier League", 82));
        players.add(new Forward("Leroy Sane", 85, "Germany", "Bundesliga", 83));
        players.add(new Forward("Kingsley Coman", 84, "France", "Bundesliga", 82));
        players.add(new Forward("Marcus Rashford", 84, "England", "Premier League", 82));
        players.add(new Forward("Lautaro Martinez", 86, "Argentina", "Serie A", 84));
        players.add(new Forward("Victor Osimhen", 87, "Nigeria", "Serie A", 85));
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players); // Return copy to avoid modification
    }

    public List<Player> getRandomOptions(String type, int count) {
        try {
            List<Player> filtered = players.stream().filter(p -> p != null && p.getPosition() != null && p.getPosition().equals(type)).collect(Collectors.toList());
            Collections.shuffle(filtered);
            return filtered.subList(0, Math.min(count, filtered.size()));
        } catch (Exception e) {
            System.out.println("Error in getRandomOptions: " + e.toString()); // Log to console for debug
            return new ArrayList<>(); // Return empty to avoid crash
        }
    }

    // For string display
    public String getOptionsString(List<Player> options) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < options.size(); i++) {
            sb.append(i + 1).append(": ").append(options.get(i)).append("\n");
        }
        return sb.toString();
    }
}
