// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 11 - Hash Tables
// Resources used: Used ChatGPT to figure out to use Suppress Warnings for this error i got
/*
There was a compile-time error:
Note: src/HashTable.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.
 */

package hash;

import java.sql.Array;
import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Hash Table implementation.
 *
 * @param <K>
 * @param <V>
 */
public class HashTable<K,V> implements SimpleMap<K,V>{

    private static final int INITIAL_CAP = 5;  // a default initial capacity (set low for initial debugging)
    private int currentCapacity = INITIAL_CAP;

    /*
     * Here are some hints about how to declare your hash table.
     * If you're using an ArrayList, it might look like this:
     * 		private ArrayList<HashNode<K, V>> table;
     * Note that you cannot declare an array of generics (i.e., an array of HashNodes) like this:
     *          private LinkedList<HashNode<K,V>>[] table;
     * but see here https://programming.guide/java/generic-array-creation.html for workarounds.
     */

    /* YOU WILL LIKELY WANT MORE PRIVATE VARIABLES HERE */
    private LinkedList<HashNode<K,V>>[] table;
    private int size;

    public HashTable() {  // default constructor sets capacity to default value
        this(INITIAL_CAP);
    }

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {  // constructor sets capacity to given value
        /* TODO: IMPLEMENT THIS METHOD */
        /*
         * Here are some hints about how to allocate memory for your hash table.
         * If you're using an array, it might look like this:
         * 		this.table = (HashNode<K,V>[]) new HashNode<?,?>[initialCapacity];
         * If you're using an ArrayList, it might look like this:
         * 		this.table = new ArrayList<>(capacity); // sets list's initial capacity
         */
        this.currentCapacity = capacity;
        this .size = 0;
        table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            this.table[i] = new LinkedList<>();
        }
    }

    public int getSize() { return size; }

    // insert() adds a new key/value pair if the key is not found, otherwise it replaces
    //    the existing key's value
    @Override
    public void insert(K key, V value) {
        /* TODO: IMPLEMENT THIS METHOD */
        if (contains(key) == false) {
            int code = key.hashCode();
            int index = Math.abs(code % table.length);
            LinkedList<HashNode<K,V>> list = table[index];
            list.add(new HashNode<>(key, value));
            this.size++;
        }
        else {
            int code = key.hashCode();
            int index = Math.abs(code % table.length);
            LinkedList<HashNode<K,V>> list = table[index];
            for (HashNode<K,V> node : list) {
                node.setValue(value);
            }
        }
        // Overflow checking
        double ratio = (double) size / (double) currentCapacity;
        if (ratio > 1) {
            resizeHelper();
        }
    }

    @SuppressWarnings("unchecked")
    private void resizeHelper() {
        int newCapacity = currentCapacity * 2;
        LinkedList<HashNode<K, V>>[] newTable = new LinkedList[newCapacity];;
        for (int i = 0; i < newCapacity; i++) {
            newTable[i] = new LinkedList<HashNode<K,V>>();
        }

        for (LinkedList<HashNode<K, V>> list : table) {
            for (HashNode<K, V> hashnode : list) {
                int newIndex = Math.abs(hashnode.getKey().hashCode() % newCapacity);
                newTable[newIndex].add(new HashNode<>(hashnode.getKey(), hashnode.getValue()));
            }
        }

        this.table = newTable;
        this.currentCapacity = newCapacity;
    }

    @Override
    public V retrieve(K key) {
        /* TODO: IMPLEMENT THIS METHOD */
        int index = Math.abs(key.hashCode() % table.length);
        LinkedList<HashNode<K, V>> list = table[index];
        for (HashNode<K, V> node : list) {
            if (node.getKey().equals(key)) {
                return node.getValue();
            }
        }
        return null;
    }

    @Override
    public boolean contains(K key) {
        /* TODO: IMPLEMENT THIS METHOD */
        int index = Math.abs(key.hashCode() % table.length);
        LinkedList<HashNode<K, V>> list = table[index];
        for (HashNode<K, V> node : list) {
            if (node.getKey().equals(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void remove(K key) {
        /* TODO: IMPLEMENT THIS METHOD */
        int index = Math.abs(key.hashCode() % table.length);
        LinkedList<HashNode<K, V>> list = table[index];
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getKey().equals(key)) {
                list.remove(i);
                size--;
                return;
            }
        }
    }


    /*
     * OPTIONAL HELPER METHODS: The next two methods will let you print out your
     * entire hash table, or let you make sure all keys that hash to a single
     * bucket's index get stored as they should in your table. You'll need to
     * implement the second method; it depends on how you store entries and
     * handle collisions. This is NOT required, but you may find it helpful when
     * debugging and testing your code.
     */

    public void printHashTable() {
        for (int idx=0; idx < this.currentCapacity; ++idx) {
            System.out.print(idx + ": ");
            printEntriesByIndex(idx);
        }
    }

    private void printEntriesByIndex(int idx) {
        /*
         * To implement this method to help print out one bucket of your hash table, you need to determine:
         * a) If there are no key/value pairs in the bucket idx, print "no entries"
         * b) If there are key/value pairs at that bucket, use a loop to print each one.
         *    Best to use System.out.print() and not println() so they're all on one line.
         * c) At the end of that loop, do System.out.println() to print a new line.
         */
        LinkedList<HashNode<K, V>> list = table[idx];
        if (list.size() == 0) {
            System.out.println("no entries");
        } else {
            for (HashNode<K, V> node : list) {
                System.out.print("(" + node.getKey() + ", " + node.getValue() + ") ");
            }
            System.out.println();
        }
    }

}

