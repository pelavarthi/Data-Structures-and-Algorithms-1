
import java.util.*;

/* Driver for manipulating tasks
 * Author:  Briana Morrison
 * April 2023
 */
public class TesterPQ {

    public static void main(String[] args) {
        PQArr pq = new PQArr(5);

        boolean done = false;
        Scanner scan = new Scanner(System.in);

        do {
            // menu to process Task list
            printMenu();
            System.out.print("Enter choice:  ");
            int choice = scan.nextInt();
            String trash = scan.nextLine();
            switch(choice) {
                case 1: // print(list);
                    System.out.println(pq);
                    break;
                case 2: //add
                    System.out.print("Enter task:  ");
                    String n = scan.nextLine();
                    System.out.print("Enter priority:  ");
                    int p = scan.nextInt();
                    trash = scan.nextLine();
                    Task toAdd = new Task(n, p);
                    pq.add(toAdd);

                    break;
                case 3: // remove
                    Task t = pq.remove();
                    System.out.println("The following task has been removed:  " + t);
                    break;
                case 4: // clear
                    System.out.println("Clearing the task list.");
                    pq.clear();
                    break;
                case 5: // size
                    System.out.println("The size of the task list is " + pq.size());
                    break;
                case 6: // next task
                    System.out.println("The next task to be done is " + pq.peek());
                    break;
                case 7: // contains
                    System.out.println("Enter task to find");
                    String inName = scan.nextLine();
                    Task tofind = new Task(inName);
                    if (pq.contains(tofind))
                        System.out.println("Task found!");
                    else
                        System.out.println("Task not found!");
                    break;
                case 8:  System.out.println("Closing task list.");  done = true; break;
                default:  System.out.println("Error, invalid selection");
            }
        } while (!done);

    }

    public static void printMenu()
    {
        System.out.println("1. Print the task list");
        System.out.println("2. Add a task");
        System.out.println("3. Remove a task");
        System.out.println("4. Clear the task list");
        System.out.println("5. Size of task list");
        System.out.println("6. Next task to do");
        System.out.println("7. Does task list contain this task?");
        System.out.println("8. Quit");
    }

}
