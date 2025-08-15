// Name: Pranav Elavarthi
// Computing ID: rzg8qh

import java.util.ArrayList;
public class Puzzle<T> {
    // data is an ArrayList of ArrayLists
    private ArrayList< ArrayList<T> > data;

    public Puzzle() {
        data = new ArrayList< ArrayList<T> >();
    }

    // fill data with information from parameter array.
    // there are lines number of rows, data is in array, and delim indicates the end of a row
    // you may assume there are always lines number of delims in array
    public void fill(int lines, T[] array, T delim) {
        int placeholder = 0;
        for (int i = 0; i < lines; i++) {
            ArrayList<T> row = new ArrayList<T>();
            while (placeholder < array.length && array[placeholder].equals(delim) == false) {
                row.add(array[placeholder]);
                placeholder++;
            }
            placeholder++;
            data.add(row);
        }
    }

    // return the value at row, col, where each start at 1.
    // if value does not exist or is not there, return null.
    public T query(int row, int col) {
        if (row <= 0 || row > data.size()) {
            return null;
        }
        else {
            ArrayList<T> rowArray = data.get(row-1);
            if (col <= 0 || col > rowArray.size()) {
                return null;
            }
            else {
                return rowArray.get(col-1);
            }
        }
    }

    public String toString() {
        String result = "data contents: \n";
        for (int i = 0; i < data.size(); i++)
            result += data.get(i).toString() + "\n";
        return result;
    }

}
