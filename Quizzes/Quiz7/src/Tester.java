/**
 * Trinary Search Tree Tester class. Does some simple inserts followed by Inorder traversal, then goes
 * into menu driven testing.
 * @author Briana Morrison
 *
 */
import java.util.Scanner;
public class Tester {
    public static void main(String[] args) {

       // first some simple tests
       TrinarySTree tree = new TrinarySTree();
       Student s1 = new Student("Minnie", "Mouse", 12345);
       Student s2 = new Student("Mickey", "Mouse", 54321);
       Student s3 = new Student("John", "Smith", 332211);
       Student s4 = new Student ("John", "Smith", 876543);

       tree.insert(s1);
       tree.insert(s2);
       tree.insert(s3);
       tree.insert(s4);
       System.out.println(tree.getInOrder());

       // menu tester
       tree = new TrinarySTree();
       boolean done = false;
       Scanner scan = new Scanner(System.in);

       do {
          // menu to process Trinary Tree operations
          printMenu();
          System.out.print("Enter choice:  ");
          int choice = scan.nextInt();
          String trash = scan.nextLine();
          switch(choice) {
             case 1: //insert value
                System.out.print("Enter first name of student:  ");
                String fname = scan.nextLine();
                System.out.print("Enter last name of student:  ");
                String lname = scan.nextLine();
                System.out.print("Enter ID of student:  ");
                long p = scan.nextLong();
                trash = scan.nextLine();
                Student stu = new Student(fname, lname, p);
                tree.insert(stu);
                break;

             case 2: // find a value
                System.out.print("Enter ID of student to find:  ");
                long target = scan.nextLong();
                Student found = tree.find(target);
                if (found != null)
                   System.out.println("Student found : " + found);
                else
                   System.out.println("Stduent not found!");
                break;

             case 3: // size
                System.out.println("There are " + tree.getSize() + " elements in tree.");
                break;
             case 4: // print(list);
                System.out.println(tree.getInOrder());
                break;

             case 0:  System.out.println("Closing tester.");  done = true; break;
             default:  System.out.println("Error, invalid selection");
          }
       } while (!done);
    }

   public static void printMenu() {
      System.out.println("1. Insert a value");
      System.out.println("2. Find a value");
      System.out.println("3. Size of linked list");
      System.out.println("4. Inorder traversal");
      System.out.println("0. Quit");
   }
}
