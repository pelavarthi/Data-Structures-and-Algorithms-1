import java.util.Scanner;

public class NameAge {
    public static void main(String[] args) {
        System.out.println("What is your name?");
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        System.out.println("What is your age?");
        scan = new Scanner(System.in);
        int age = scan.nextInt();
        int year = 2024 - age;
        System.out.println("Hi " + name + "! You were born in: " + year + " or " + (year - 1));
    }
}
