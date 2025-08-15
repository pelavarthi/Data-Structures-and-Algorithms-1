// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 5 - Vectors
// Resources used: None

package vector;

import java.util.Arrays;

@SuppressWarnings("unchecked")
public class Vector<T> implements SimpleList<T> {

	// Instance Fields
	private T[] itemArray;
	private int size = 0;
	private static final int INITIAL_CAPACITY = 100;

	// Constructors
	public Vector() {
		this(INITIAL_CAPACITY);  // calls the other constructor that takes an int parameter
	}
	
	public Vector(int capacity) {
		this.itemArray = (T[]) new Object[capacity];
		this.size = 0;
	}

	public int capacity() {
		return this.itemArray.length;
	}

	/**
	 * When the underlying array fills up, we need to somehow resize it to accommodate the
	 * Vectors's elements.
	 * Ignores the request if the requested new capacity is too small to fit the elements
	 * already in the Vector
	 */
	public void resize(int newCapacity) {
		// TODO: Implement this method
		T[] newArray = (T[]) new Object[newCapacity];
		for (int i = 0; i < size; i++) {
			newArray[i] = itemArray[i];
		}
		itemArray = newArray;
	}

	// Returns instance variable size
	@Override
	public int size() {
		// TODO: Implement this method
		return size;
	}

	// Clears all data from array and start new
	@Override
	public void clear() {
		// TODO: Implement this method
		itemArray = (T[]) new Object[INITIAL_CAPACITY];
		size = 0;
	}

	// Uses the insertAt index, to insertAtTail
	@Override
	public void insertAtTail(T item) {
		// TODO: Implement this method
//		if (size < itemArray.length) {
//			itemArray[size] = item;
//		}
//		else {
//			T[] newItemArray = (T[]) new Object[itemArray.length * 2];
//			for (int i = 0; i < itemArray.length; i++) {
//				newItemArray[i] = itemArray[i];
//			}
//			itemArray = newItemArray;
//			itemArray[size] = item;
//		}
//		size++;
		insertAt(size, item);
	}

	// Uses the insertAt index, to insertAtHead
	@Override
	public void insertAtHead(T item) {
		// TODO: Implement this method
		insertAt(0, item);
	}

	// Inserts item T by recopying everythinb before index, adding item, and then shifting everything after index down
	@Override
	public void insertAt(int index, T item) {
		// TODO: Implement this method
		if (index < 0 || index > size) {
			return;
		}

		if (size == itemArray.length) {
			T[] tempArray = (T[]) new Object[itemArray.length*2];
			for (int i = 0; i < index; i++) {
				tempArray[i] = itemArray[i];
			}
			tempArray[index] = item;
			for (int i = index; i < size; i++) {
				tempArray[i + 1] = itemArray[i];
			}
			itemArray = tempArray;
		}
		else {
			T[] tempArray = (T[]) new Object[itemArray.length];
			for (int i = 0; i < index; i++) {
				tempArray[i] = itemArray[i];
			}
			tempArray[index] = item;
			for (int i = index; i < size; i++) {
				tempArray[i + 1] = itemArray[i];
			}
			itemArray = tempArray;
		}
		size++;
	}

	// Removes last item
	@Override
	public T removeAtTail() {
		// TODO: Implement this method
		T item = itemArray[size - 1];
		itemArray[size - 1] = null;
		size--;
		return item;
	}

	// Removes first item
	@Override
	public T removeAtHead() {
		// TODO: Implement this method
		T item = itemArray[0];
		T[] tempArray = (T[]) new Object[itemArray.length];
		for (int i =0; i < size-1; i++ ) {
			tempArray[i] = itemArray[i+1];
		}
		itemArray = tempArray;
		size--;
		return item;
	}

	// Returns index of item
	@Override
	public int find(T item) {
		// TODO: Implement this method
		for (int i = 0; i < size; i++) {
			if (itemArray[i].equals(item)) {
				return i;
			}
		}
		return -1;
	}

	// Returns item at index
	@Override
	public T get(int index) {
		// TODO: Implement this method
		return itemArray[index];
	}

	/*
	 * This toString() method allow you to print a nicely formatted version of your Vector. E.g.
	 *     System.out.println( myVector );
	 * It uses utility methods in the Java Arrays library.
	 */
	@Override
	public String toString() {
//		return Arrays.toString(this.itemArray); // prints entire array from 0 to capacity-1
		return Arrays.toString(Arrays.copyOfRange(this.itemArray, 0, this.size)); // prints from 0 to size-1
	}

}
