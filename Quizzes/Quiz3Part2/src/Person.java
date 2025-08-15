// Aditya Sharma
// zjz9xr


/* Represents a person class */
public class Person {
    private String firstName = "";
    private String lastName = "";
    private boolean deceased;
    private int birthYear;

    /* default constructor */
    public Person(){
        firstName = "";
        lastName = "";
    }

    /* overloaded constructor
       takes in a single string and splits it where there is a space
       everything before first space is first name, everything after is last name */
    public Person(String nm) {
        int loc = nm.indexOf(" ");
        if (loc != -1) {
            setFirstName(nm.substring(0, loc));
            setLastName(nm.substring(loc + 1));
        }
    }

    /* overloaded constructor
       same rules for name - splits at space */
    public Person(String nm, int yr, boolean dead) {
        int loc = nm.indexOf(" ");
        if (loc != -1) {
            setFirstName(nm.substring(0, loc));
            setLastName(nm.substring(loc + 1));
        }
        setBirthYear(yr);
        setDeceased(dead);
    }

    /* getters */
    public String getFirstName() { return firstName;}
    public String getLastName() { return lastName;}
    public String getName() { return firstName + " " + lastName; }
    public int getBirthyear() { return birthYear;}
    public boolean getDeceased() { return deceased;}


    public void setFirstName(String nm) {
        if (nm.length() >= 0)
            firstName = nm;
    }

    public void setLastName(String nm) {
        if (nm.length() >= 0)
            lastName = nm;
    }

    public void setBirthYear(int yr) {
        if (yr > 0 && yr < 2023)
            birthYear = yr;
    }

    public void setDeceased(boolean dead) {
        deceased = dead;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (this == o) return true;
        if (o instanceof Person) {
            Person p = (Person) o;
            if (p.getName().equalsIgnoreCase(getName()) &&
                    p.birthYear == birthYear &&
                    p.deceased == deceased)
                return true;
        }
        return false;
    }

    /* to string prints full name, birth year and is or is not deceased. */
    public String toString() {
        String result = getName() + " born in " + birthYear + " is ";
        result += deceased ? "" : "not ";
        return result + "deceased.";
    }

}

