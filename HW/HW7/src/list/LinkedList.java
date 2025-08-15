// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 7 - LinkedList Queue
// Resources used: None

package list;

/**
 * 
 * A custom built linked list
 * T here is the type the list stores
 */
public class LinkedList<T> implements SimpleList<T>{

	/* Dummy head and tail */
	private ListNode<T> head, tail;
	private int size;
	
	public LinkedList() {
		/* TODO: Implement this method */
		size = 0;
		head = new ListNode<>(null);
		tail = new ListNode<>(null);
		head.next = tail;
		tail.prev = head;
	}
	
	public int size() {
		/* TODO: Implement this method */  
		return size;
	}
	
	/**
	 * Clears out the entire list
	 */
	public void clear() {
		/* TODO: Implement this method */
		head = new ListNode<>(null);
		tail = new ListNode<>(null);
		head.next = tail;
		tail.prev = head;
		size = 0;
	}
	
	/**
	 * Inserts new data at the end of the list (i.e., just before the dummy tail node)
	 * @param data
	 */
	public void insertAtTail(T data) {
		/* TODO: Implement this method */
		ListNode<T> newNode = new ListNode<>(data);
		ListNode<T> tempNode = tail.prev;
		tempNode.next = newNode;
		tail.prev = newNode;
		newNode.next = tail;
		newNode.prev = tempNode;
		size++;
	}
	
	/**
	 * Inserts data at the front of the list (i.e., just after the dummy head node
	 * @param data
	 */
	public void insertAtHead(T data) {
		/* TODO: Implement this method */
		ListNode<T> second = head.next;
		ListNode<T> first = new ListNode<>(data);
		head.next = first;
		first.prev = head;
		first.next = second;
		second.prev = first;
		size++;
	}
	
	/**
	 * Inserts node such that index becomes the position of the newly inserted data
	 * @param data
	 * @param index
	 */
	public void insertAt(int index, T data) {
		/* TODO: Implement this method */
		if (index < 0 || index > size) {
			// do nothing
		}
		else {
			ListNode<T> curNode = head;
			ListNode<T> newNode = new ListNode<>(data);
			int i = 0;
			while (i < index) {
				curNode = curNode.next;
				i++;
			}
			ListNode<T> temp = curNode.next;
			curNode.next = newNode;
			newNode.prev = curNode;
			newNode.next = temp;
			temp.prev = newNode;
			size++;
		}
	}
	
	/**
	 * Inserts data after the node pointed to by iterator
	 */
	public void insert(ListIterator<T> it, T data) {
		/* TODO: Implement this method */
		if (it.curNode == tail) {
			insertAtTail(data);
		}
		else {
			ListNode<T> cur = it.curNode;
			ListNode<T> three = cur.next;
			ListNode<T> newNode = new ListNode<>(data);
			cur.next = newNode;
			newNode.prev = cur;
			three.prev = newNode;
			newNode.next = three;
		}
		size++;
	}
	
	
	
	public T removeAtTail(){
		if (size == 0) {
			return null;
		}
		/* TODO: Implement this method */
		ListNode<T> removed = tail.prev;
		ListNode<T> t = tail.prev;
		ListNode<T> newTail = t.prev;
		newTail.next = tail;
		tail.prev = newTail;
		size--;
		return removed.getData();
	}
	
	public T removeAtHead(){
		if (size == 0) {
			return null;
		}
		/* TODO: Implement this method */
		ListNode<T> removed = head.next;
		ListNode<T> newHead = head.next.next;
		head.next = newHead;
		newHead.prev = head;
		size--;
		return removed.getData();
	}
	
	/**
	 * Remove based on Iterator position
	 * Sets the iterator to the node AFTER the one removed
	 */
	public T remove(ListIterator<T> it) {
		if (size == 0) {
			return null;
		}
		/* TODO: Implement this method */  
		ListNode<T> removed = it.curNode;
		ListNode<T> before = removed.prev;
		ListNode<T> next = removed.next;
		before.next = next;
		next.prev = before;
		it = new ListIterator<>(next);
		size--;
		return removed.getData();
	}
	
	/**
	 * Returns index of first occurrence of the data in the list, or -1 if not present
	 * @param data
	 * @return
	 */
	public int find(T data) {
		/* TODO: Implement this method */
		if (size == 0) {
			return -1;
		}
		ListNode<T> node = head;
		int i = -1;
		node = node.next;
		i++;
		while (node != tail && node != null) {
			if (node.getData().equals(data)) {
				return i;
			}
			i++;
			node = node.next;
		}
		return -1;
	}
	
	/**
	 * Returns the data at the given index, null if anything goes wrong (index out of bounds, empty list, etc.)
	 * @param index
	 * @return
	 */
	public T get(int index) { 
		/* TODO: Implement this method */
		int i = 0;
		ListNode<T> curNode = head.next;
		while (curNode != tail) {
			if (i == index) {
				return curNode.getData();
			}
			else {
				i++;
				curNode = curNode.next;
			}
		}
		return null;
	}
	
	/**
	 * Returns the list as space separated values
	 */
	public String toString() {
		String toRet = "[";
		
		ListNode<T> curNode = head.next;
		while(curNode != tail) {
			toRet += curNode.getData() + ", ";
			curNode = curNode.next;
		}
		
		return toRet + "]";
	}
	
	/* Return iterators at front and end of list */
	public ListIterator<T> front(){ 
		/* TODO: Implement this method */  
		return new ListIterator<>(head.next);
	}

	public ListIterator<T> back(){
		/* TODO: Implement this method */ 
		return new ListIterator<>(tail.prev);
	}
}
