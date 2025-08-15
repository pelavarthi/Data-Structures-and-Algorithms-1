import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> intList = new ArrayList<>();
        ArrayList<String> stringList = new ArrayList<>();
        ArrayList<Book> bookList = new ArrayList<>();

        Random random = new Random();
        for (int i = 0; i < 100; i++) {
            int rand = random.nextInt(100);
            intList.add(rand);
        }

        stringList.add("a");
        stringList.add("b");
        stringList.add("c");
        stringList.add("d");
        stringList.add("A");
        stringList.add("B");
        stringList.add("C");
        stringList.add("D");
        stringList.add("1");
        stringList.add("2");

        Book b;
        for (int i = 0; i < 5; i++) {
            int rand = random.nextInt(100);
            b = new Book(rand);
            bookList.add(b);
        }

        System.out.println(intList);
        System.out.println(stringList);
        System.out.println(bookList);
    }
}
