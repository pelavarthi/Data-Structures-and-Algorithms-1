// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: JavaIntro
// Resources used: https://www.geeksforgeeks.org/generating-random-numbers-in-java/

import java.util.Random;

public class JavaIntro {
    public static void main(String[] args) {
        // System.out.println(fuzzbizz(2, 3, 11));
        // System.out.println(hilo(100, 50));
        /*
        int [] arr1 = {1, 2, 2, 3, 4, 4}; // declares an array of these values
        System.out.println(countRuns(arr1));
        int [] arr2 = {1, 1, 2, 1, 1};
        System.out.println(countRuns(arr2));
        int [] arr3 = {1, 1, 1, 1, 1};
        System.out.println(countRuns(arr3));
         */
        /*
        System.out.println(rpsls("rock", "spock"));
        System.out.println(rpsls("paper", "rock"));
        System.out.println(rpsls("paper", "paper"));
         */
    }

    public static int hilo(int max, int target) {
        Random random = new Random();
        int min = 0;
        int count = 0;
        int guess = random.nextInt((max - min) + 1) + min;
        count++;
        if (guess == target) {
            return count;
        }
        while (guess != target) {
            if (guess < target) {
                min = guess + 1;
                guess = random.nextInt((max - min) + 1) + min;
                count++;
            }
            else {
                max = guess - 1;
                guess = random.nextInt((max - min) + 1) + min;
                count++;
            }
        }
        return count;
    }

    public static int rpsls(String userChoice, String computerChoice) {
        if (userChoice.equalsIgnoreCase(computerChoice)) {
            return -1;
        }
        if (userChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("paper")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("rock")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("lizard")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("lizard") && computerChoice.equalsIgnoreCase("spock")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("spock") && computerChoice.equalsIgnoreCase("scissors")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("lizard")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("lizard") && computerChoice.equalsIgnoreCase("paper")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("spock")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("spock") && computerChoice.equalsIgnoreCase("rock")) {
            return 1;
        }
        if (userChoice.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("scissors")) {
            return 1;
        }



        if (computerChoice.equalsIgnoreCase("scissors") && userChoice.equalsIgnoreCase("paper")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("paper") && userChoice.equalsIgnoreCase("rock")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("rock") && userChoice.equalsIgnoreCase("lizard")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("lizard") && userChoice.equalsIgnoreCase("spock")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("spock") && userChoice.equalsIgnoreCase("scissors")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("scissors") && userChoice.equalsIgnoreCase("lizard")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("lizard") && userChoice.equalsIgnoreCase("paper")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("paper") && userChoice.equalsIgnoreCase("spock")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("spock") && userChoice.equalsIgnoreCase("rock")) {
            return 0;
        }
        if (computerChoice.equalsIgnoreCase("rock") && userChoice.equalsIgnoreCase("scissors")) {
            return 0;
        }
        return -1;
    }

    public static String fuzzbizz(int one, int two, int input) {
        boolean fuzz = false;
        boolean bizz = false;
        int remainder = input % one;
        if (remainder == 0) {
            fuzz = true;
        }
        remainder = input % two;
        if (remainder == 0) {
            bizz = true;
        }
        if (fuzz && bizz) {
            return "fuzzbizz";
        } else if (fuzz) {
            return "fuzz";
        } else if (bizz) {
            return "bizz";
        }
        else {
            return "none";
        }
    }


    public static int countRuns(int[] numbers) {
        boolean inRun = false;
        int count = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (inRun && numbers[i] != numbers[i - 1]) {
                inRun = false;
            }
            if (!inRun && numbers[i] == numbers[i - 1]) {
                inRun = true;
                count++;
            }
        }
        return count;
    }
}
