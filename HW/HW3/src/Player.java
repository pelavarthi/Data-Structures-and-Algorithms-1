// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: HW 3 - Soccer
// Resources used: None

// Player class for UVA soccer player
public class Player {
    // instance fields for attributes of a UVA soccer player
    String name;
    String position;
    int minutes;
    int goals;
    int assists;
    double percentOnGoal;

    // Default constructor for the Player object that assigns default values to instance fields
    public Player() {
        this.name = "";
        this.position = "";
        this.minutes = 0;
        this.goals = 0;
        this.assists = 0;
        this.percentOnGoal = 0.0;
    }

    // Constructor with inputs for Player class, validates data and initializes instance fields
    public Player(String name, String position, int minutes, int goals, int assists, double percentOnGoal) {
        if (name == null) {
            this.name = "";
        }
        else{
            this.name = name;
        }
        if (position == null) {
            this.position = "";
        }
        else {
            if (position.equalsIgnoreCase("goalie") || position.equalsIgnoreCase("midfield") || position.equalsIgnoreCase("forward") || position.equalsIgnoreCase("defense")){
                this.position = position;
            }
            else {
                this.position = "";
            }
        }
        if (minutes < 0) {
            this.minutes = 0;
        }
        else {
            this.minutes = minutes;
        }
        if (goals < 0) {
            this.goals = 0;
        }
        else {
            this.goals = goals;
        }
        if (assists < 0) {
            this.assists = 0;
        }
        else {
            this.assists = assists;
        }
        if (percentOnGoal < 0) {
            this.percentOnGoal = 0;
        }
        else {
            this.percentOnGoal = percentOnGoal;
        }
    }


    // validates input and sets the name instance field to the input
    public void setName(String name) {
        if (name == null || name.equals("")) {

        }
        else{
            this.name = name;
        }
    }
    // returns the name instance field
    public String getName() {
        return name;
    }

    // validates input and sets position instance field to given String
    public void setPosition(String position) {
        if (position.equalsIgnoreCase("goalie") || position.equalsIgnoreCase("midfield") || position.equalsIgnoreCase("forward") || position.equalsIgnoreCase("defense")){
            this.position = position;
        }
    }
    // returns the String position instance field
    public String getPosition() {
        return position;
    }
    // returns the int for minutes played instance field
    public int getMinutes() {
        return minutes;
    }
    // returns the int for goals scored instance field
    public int getGoals() {
        return goals;
    }
    // returns the int for assists made instance field
    public int getAssists() {
        return assists;
    }
    // returns the double for percent of shots on goal instance field
    public double getSOG() {
        return percentOnGoal;
    }
    // takes and validates input for percentonGoal instance field and sets the value
    public void setSOG(double percentOnGoal) {
        if (percentOnGoal < 0) {
            this.percentOnGoal = 0;
        }
        else {
            this.percentOnGoal = percentOnGoal;
        }
    }

    // returns String of all instance fields in a row separated by spaces
    public String toString() {
        return name + " " + position + " " + minutes + " " + goals + " " + assists + " " + percentOnGoal;
    }
    // returns true if this player and input player have same name, position, minutes, and percentOnGoal instance fields, otherwise false
    public boolean equals(Player p) {
        if (name.equalsIgnoreCase(p.getName()) && position.equalsIgnoreCase(p.getPosition()) && minutes == p.getMinutes() && percentOnGoal==p.getSOG()) {
            return true;
        }
        return false;
    }
}
