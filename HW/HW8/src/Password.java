// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 8 - Password
// Resources used: None

import java.util.Random;

public class Password {
    // Field storing password
    private String password;

    // Default constructor
    public Password() {
        this.password = "";
    }
    // Constructor with argument; Makes checks before assigning value otherwise sets equal to ""
    public Password(String newPass) {
        password = "";
        boolean containsNum = containsNumber(newPass, 0);
        boolean equalsOld = equalsNewPass(newPass,0);
        int halfPos = password.length()/2;
        boolean different = succificientlyDifferent(newPass,halfPos);
        if (containsNum && !equalsOld && different) {
            password = newPass;
        }
    }
    // Returns password
    public String getPassword() {
        return password;
    }

    // Returns false if crosses end, otherwise keeps checking and adding to the index
    public boolean containsNumber(String newPass, int index) {
        if (index == newPass.length()) {
            return false;
        }
        else {
            if (newPass.charAt(index) == '0' || newPass.charAt(index) == '1' || newPass.charAt(index) == '2' || newPass.charAt(index) == '3' || newPass.charAt(index) == '4' || newPass.charAt(index) == '5' || newPass.charAt(index) == '6' || newPass.charAt(index) == '7' || newPass.charAt(index) == '8' || newPass.charAt(index) == '9') {
                return true;
            }
            else {
                return containsNumber(newPass, index+1);
            }
        }
    }

    // Returns true if reached the end; false if different size; Loops through checking each and iterating index;
    public boolean equalsNewPass(String newPass, int index) {
        if (password.length() != newPass.length()) {
            return false;
        }
        if (index == password.length()) {
            return true;
        }
        else {
            return password.charAt(index)==newPass.charAt(index) && equalsNewPass(newPass,index+1);
        }
    }

    // Checks if different and adds or doesnt and iterates index
    public int countDifferences(String newPass, int index) {
        if (index >= newPass.length() && index >= password.length()) {
            return 0;
        }
        if (index >= password.length() && index < newPass.length()) {
            return 1 + countDifferences(newPass,index+1);
        }
        if (index >= newPass.length() && index < password.length()) {
            return 1 + countDifferences(newPass,index+1);
        }
        if (newPass.charAt(index) != password.charAt(index)) {
            return 1 + countDifferences(newPass,index+1);
        }
        else {
            return countDifferences(newPass,index+1);
        }
    }

    // Calls count differences to see if its enough
    public boolean succificientlyDifferent(String newPass, int minDiff) {
        int countDiff = countDifferences(newPass, 0);
        return countDiff >= minDiff;
    }

    // Calls other methods to check conditions and sets password if passes
    public boolean setPassword(String newPass) {
        boolean containsNum = containsNumber(newPass,0);
        boolean equalsOld = equalsNewPass(newPass,0);
        int halfPos = password.length()/2;
        boolean different = succificientlyDifferent(newPass,halfPos);
        if (containsNum && !equalsOld && different) {
            password = newPass;
            return true;
        }
        return false;
    }

    // gets first letter and last adds random number of *, and returns String
    public String toString() {
        Random random = new Random();
        int randInt = random.nextInt(20)+1;
        String toReturn = password.substring(0, 1);
        for (int i = 0; i < randInt; i++) {
            toReturn = toReturn + "*";
        }
        toReturn = toReturn + password.substring(password.length()-1);
        return toReturn;
    }

    // Returns if the two password strings are equal
    public boolean equals(Password other) {
        if (other == null) {
            return false;
        }
        return password.equals(other.getPassword());
    }
}
