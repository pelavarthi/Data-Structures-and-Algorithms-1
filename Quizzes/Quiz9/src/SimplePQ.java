//package main;
/**
 * Interface for a generic priority queue data-structure
 * @author Briana Morrison
 *
 * @param <T> datatype stored in priority queue
 */

public interface SimplePQ<T> {
    /**
     * Add the given element to the priority queue
     * @param element
     */
    public void add(T element);

    /**
     * Remove all elements from the priority queue; clear it
     * @param
     */
    public void clear();

    /**
     * return true iff this value is already in the priority queue
     * @param element
     */
    public boolean contains(T element);

    /**
     * returns item with highest priority; null if priority queue is empty; no change to priority queue
     * @return element
     */
    public T peek();

    /**
     * removes and returns item with highest priority; null if priority queue is empty
     * @return element
     */
    public T remove();

    /**
     * return the number of elements in the priority queue
     * @return number of elements
     */
    public int size();
}
