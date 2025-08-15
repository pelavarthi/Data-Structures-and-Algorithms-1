// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 12 - Priority Queue
// Resources used: None

package pq;
import java.util.ArrayList;

public class MyPriorityQueue<T extends Comparable<T>>{
    private ArrayList<T> heap;
    private int availableSpot;

    public MyPriorityQueue(){
        this.heap = new ArrayList<>();
        this.availableSpot = 0;
    }

    public void clear() {
        this.heap = new ArrayList<>();
        this.availableSpot = 0;
    }

    public void add(T t) {
        this.heap.add(t);
        trickleUp(availableSpot);
        availableSpot++;
    }

    private void trickleUp(int index) {
        int parentIndex = (index - 1) / 2;
        if (parentIndex >= 0 && heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
            T temp = heap.get(index);
            T parent = heap.get(parentIndex);
            heap.set(index, parent);
            heap.set(parentIndex, temp);
            trickleUp(parentIndex);
        }
    }

    public T remove() {
        if (availableSpot == 0) {
            return null;
        }
        T root = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (heap.isEmpty() == false) {
            heap.set(0, last);
            trickleDown(0);
        }
        availableSpot--;
        return root;
    }

    public void trickleDown(int index) {
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        int largestNode = index;

        if (left < heap.size() && heap.get(left).compareTo(heap.get(largestNode)) < 0) {
            largestNode = left;
        }
        if (right < heap.size() && heap.get(right).compareTo(heap.get(largestNode)) < 0) {
            largestNode = right;
        }

        if (largestNode != index) {
            T temp = heap.get(index);
            T largest = heap.get(largestNode);
            heap.set(index, largest);
            heap.set(largestNode, temp);

            trickleDown(largestNode);
        }
    }

    public T peek() {
        if (this.availableSpot == 0) {
            return null;
        }
        return this.heap.get(0);
    }

    public boolean contains(T element) {
        for (T obj : this.heap) {
            if (obj.equals(element)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return availableSpot;
    }

    public String toString() {
        String output = "";
        for (T obj : this.heap) {
            output += obj.toString() + "\n";
        }
        return output;
    }
}
