package draft.draft_clash;

//Abstract Player Class
public abstract class Player {

    private String name_Surname;
    private String position;
    private int cardRating; //This over here will be the card rating 1 - 100
    private String Nationality; //Place of birth 
    private String playerLeague; //The league they are currently playing in 
    private int skill; //Skill level from 1 to 100

    public Player(String name_Surname, String position, int cardRating, String Nationality, String playerLeague, int skill) {
        this.name_Surname = name_Surname;
        this.position = position;
        this.cardRating = cardRating;
        this.Nationality = Nationality;
        this.playerLeague = playerLeague;
        this.skill = skill;
    }

    public String getName_Surname() {
        return name_Surname;
    }

    public String getPosition() {
        return position;
    }

    public int getCardRating() {
        return cardRating;
    }

    public String getNationality() {
        return Nationality;
    }

    public String getPlayerLeague() {
        return playerLeague;
    }

    public int getSkill() {
        return skill;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Card Rating: %d, League: %s, Skill: %d",
                name_Surname, position, cardRating, playerLeague, skill);
    }
}



