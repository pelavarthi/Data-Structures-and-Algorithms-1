// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu

import java.util.LinkedList;
import java.util.ArrayList;

/**
 * Class for priority queue data-structure
 * will only hold Tasks that have a priority
 * Higher priorities have precedence
 * Fixed number of priorities
 * @author Briana Morrison
 *
 */
public class PQArr implements SimplePQ<Task> {
    // ArrayList to hold Tasks, sorted by priority
    // each linked list in array holds tasks of the same priority
    // priority level of Task matches index in ArrayList
    private ArrayList<LinkedList<Task> > array;
    public static int NUM_PRIORITIES;

    /*
     * Construct the priority queue
     * validates that parameter is valid
     * initializes array list of linked lists of Tasks
     * @param nump number of priority levels possible
     */
    public PQArr(int nump) {
        if (nump > 0) {
            NUM_PRIORITIES = nump;
        } else {
            NUM_PRIORITIES = 10;
        }
        array = new ArrayList<LinkedList<Task> >(NUM_PRIORITIES+1);
        for (int i = 0; i <= NUM_PRIORITIES; i++)
            array.add(new LinkedList<Task>());
    }

    /**
     * Add the given element to the priority queue
     * @param element
     */
    public void add(Task element) {
       /* TODO: Implement this method */
        int priority = element.getPriority();
        LinkedList<Task> tasks = array.get(priority);
        tasks.add(element);
    }

    /**
     * Remove all elements from the priority queue; clear it
     */
    public void clear() {
        array.clear();
    }

    /**
     * return true iff this value is already in the priority queue
     * @param element
     */
    public boolean contains(Task element) {
        /* TODO: Implement this method */
        LinkedList<Task> tasks = array.get(element.getPriority());
        for (Task t : tasks) {
            if (t.equals(element)) {
                return true;
            }
        }
        return false;
    }

    /**
     * returns item with highest priority; null if priority queue is empty; no change to priority queue
     * @return element
     */
    public Task peek() {
        /* TODO: Implement this method */
        for (int i = NUM_PRIORITIES; i > 0; i--) {
            int size = array.get(i).size();
            if (size > 0) {
                LinkedList<Task> tasks = array.get(i);
                return tasks.getFirst();
            }
        }
        return null;
    }

    /**
     * removes and returns item with highest priority; null if priority queue is empty
     * @return element
     */
    public Task remove() {
        /* TODO: Implement this method */
        for (int i = NUM_PRIORITIES; i > 0; i--) {
            int size = array.get(i).size();
            if (size > 0) {
                LinkedList<Task> tasks = array.get(i);
                return tasks.removeFirst();
            }
        }
        return null;
    }

    /**
     * return the number of elements in the priority queue
     * @return number of elements
     */
    public int size() {
        int s = 0;
        for (LinkedList x : array)
            s += x.size();
        return s;
    }

    @Override
    public String toString() {
        String result = "";
        for (LinkedList<Task> x : array)
            for (Task t : x)
                result += t.toString() + " ";
        result += "\n";
        return result;
    }

}
