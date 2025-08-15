package test;

import hash.HashTable;

public class MyTester {
    public static void main(String[] args) {
        HashTable t = new HashTable();
        t.printHashTable();
        for (int i = 0; i < 100; i++) {
            int key = i;
            String s = Integer.toString(key);
            t.insert(s, i);

        }


    }
}
