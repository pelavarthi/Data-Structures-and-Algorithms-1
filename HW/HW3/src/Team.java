// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: HW 3 - Soccer
// Resources used: https://builtin.com/machine-learning/fastest-sorting-algorithm#:~:text=and%20space%20complexities.-,Bubble%20Sort,until%20all%20elements%20are%20sorted.

// Class for team of UVA soccer players
public class Team {
    // Only instance field is an array of Player objects
    Player[] players;

    // Default constructor initializes players field to empty Player array
    public Team() {
        this.players = new Player[0];
    }
    // Takes input array of Player objects, and makes deep copies before adding them to the instance field
    public Team(Player[] input) {
        int length = input.length;
        this.players = new Player[length];
        for (int i = 0; i < length; i++) {
            String name = input[i].getName();
            String pos = input[i].getPosition();
            int mins = input[i].getMinutes();
            int goals = input[i].getGoals();
            int assists = input[i].getAssists();
            double pog = input[i].getSOG();
            Player p = new Player(name, pos, mins, goals, assists, pog);
            this.players[i] = p;
        }
    }
    // returns the players instance field which is a Player array
    public Player[] getTeam() {
        return this.players;
    }
    // takes input array of Players makes deep copies of Player objects and adds them to the instance field
    public void setTeam(Player[] input) {
        int length = input.length;
        this.players = new Player[length];
        for (int i = 0; i < this.players.length; i++) {
            String name = input[i].getName();
            String pos = input[i].getPosition();
            int mins = input[i].getMinutes();
            int goals = input[i].getGoals();
            int assists = input[i].getAssists();
            double pog = input[i].getSOG();
            Player p = new Player(name, pos, mins, goals, assists, pog);
            this.players[i] = p;
        }
    }
    // returns String of all the players information on one single line
    public String toString() {
        String output = "";
        for (int i = 0; i < this.players.length; i++) {
            output += this.players[i].toString() + " ";
        }
        return output;
    }
    // returns the Player object that had the highest int for goals attribute
    public Player mostGoals() {
        Player result = null;
        int max = 0;
        for (int i = 0; i < this.players.length; i++) {
            if (max < this.players[i].getGoals()) {
                max = this.players[i].getGoals();

                Player input = this.players[i];
                String name = input.getName();
                String pos = input.getPosition();
                int mins = input.getMinutes();
                int goals = input.getGoals();
                int assists = input.getAssists();
                double pog = input.getSOG();
                result = new Player(name, pos, mins, goals, assists, pog);
            }
        }
        return result;
    }
    // returns a double of the average percent on goal for all the players in the array for this team
    public double SOGAverage() {
        double sum = 0;
        for (int i = 0; i < this.players.length; i++) {
            sum += this.players[i].getSOG();
        }
        return (sum / (double) this.players.length);
    }
    // returns true if this team and the input team if all players are equal after sorting, otherwise false
    public boolean equals(Object other) {
        Team team = (Team) other;
        Player[] otherTeam = team.sort();

        Team myTeam = new Team(this.players);

        Player[] mySortedTeam = myTeam.sort();

        for (int i = 0; i < this.players.length; i++) {
            if (mySortedTeam[i].equals(otherTeam[i]) == false) {
                return false;
            }
        }
        return true;
    }
    // returns true if the input name is a name of a player in the array, otherwise false
    public boolean onTeam(String name) {
        for (int i = 0; i < this.players.length; i++) {
            if (this.players[i].getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    // returns the amount of players on the team at the input position
    public int positionCount(String pos) {
        int count = 0;
        for (int i = 0; i < this.players.length; i++) {
            if (this.players[i].getPosition().equalsIgnoreCase(pos)) {
                count++;
            }
        }
        return count;
    }
    // makes a deep copy of the array and all the players inside it, sorts the array based on minutes in descending order and returns this sorted array without modifying the instance field
    public Player[] sort() {
        int length = this.players.length;
        Player[] copy = new Player[length];
        for (int i = 0; i < length; i++) {
            Player input = this.players[i];
            String name = input.getName();
            String pos = input.getPosition();
            int mins = input.getMinutes();
            int goals = input.getGoals();
            int assists = input.getAssists();
            double pog = input.getSOG();
            Player result = new Player(name, pos, mins, goals, assists, pog);
            copy[i] = result;
        }



        for(int i = 0;i < length; i++){
            for(int j=0;j < length - 1; j++){
                if(copy[j].getMinutes() < copy[j+1].getMinutes()){
                    // swap using deep copies
                    Player p1 = copy[j];
                    Player p2 = copy[j+1];

                    String name = p1.getName();
                    String pos = p1.getPosition();
                    int mins = p1.getMinutes();
                    int goals = p1.getGoals();
                    int assists = p1.getAssists();
                    double pog = p1.getSOG();
                    Player result1 = new Player(name, pos, mins, goals, assists, pog);

                    String name2 = p2.getName();
                    String pos2 = p2.getPosition();
                    int mins2 = p2.getMinutes();
                    int goals2 = p2.getGoals();
                    int assists2 = p2.getAssists();
                    double pog2 = p2.getSOG();
                    Player result2 = new Player(name2, pos2, mins2, goals2, assists2, pog2);

                    copy[j] = result2;
                    copy[j+1] = result1;
                }
            }
        }

        return copy;
    }
}
