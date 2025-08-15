public class Main {
    public static void main(String[] args) {

        Book a = new Book("AAA", new Person("aaa aaa", 1900, false), 50, true);
        Book b = new Book("BBB", new Person("bbb bbb", 1910, true), 100, false);
        Book c = new Book();

        boolean good = false;
        Book[] arr = new Book[5];
        arr[0] = a;
        arr[1] = b;
        arr[2] = c;
        arr[3] = new Book("CCC", new Person("ccc ccc", 1900, true), 100, false);
        arr[4] = new Book();
        Library lib = new Library(arr);
        System.out.println(lib);

        Book[] answer = lib.getHoldings();
        if (answer.length == 5)
            good = true;

        Book[] arr2 = new Book[3];
        arr2[0] = new Book("The Stand", new Person("Stephen King", 1947, false), 1200, true);
        arr2[1] = new Book("The Pact", new Person("Jodi Picoult", 1966, false), 451, true);

        lib.setHoldings(arr2);
        System.out.println(lib);

        answer = lib.getHoldings();
        if (good && answer.length == 2)
            good = true;
        else
            good = false;
        if (good) System.out.println("GOOOOOD");

        //first let's create an array of Books
        Book [] myBooks = new Book[10];
        Person king = new Person("Stephen King", 1947, false);
        Person rowling = new Person("J.K. Rowling", 1965, false);
        Person picoult = new Person("Jodi Picoult", 1966, false);
        myBooks[0] = new Book("The Stand", king, 1200, true);
        myBooks[1] = new Book("The Pact", new Person("Jodi Picoult", 1966, false), 451, true);
        myBooks[2] = new Book("Harry Potter and the Philosopher's Stone", rowling, 224, true);
        myBooks[3] = new Book("Harry Potter and the Deathly Hallows", rowling, 607, true);
        myBooks[4] = new Book("Harry Potter and the Chamber of Secrets", rowling, 251, true);
        myBooks[5] = new Book("Mad Honey", picoult, 514, true);
        myBooks[6] = new Book("House Rules", picoult, 548, true);
        myBooks[7] = new Book("Twilight", new Person("Stephanie Meyer", 1973, false), 498, true);
        myBooks[8] = new Book("Mind in Society", new Person("L.S. Vygotsky", 1896, true), 159, false);
        myBooks[9] = new Book("Multi-Media Learning", new Person("Richard Mayer", 1947, false), 304, false);


        // now instantiate the Library calling the overloaded constructor
        Library myLibrary = new Library(myBooks);

        // now let's print the Library (call toString)
        System.out.println(myLibrary);

        // instantiate identical object
        Library otherLibrary = new Library( myBooks);

        // test equals of Library
        if ( myLibrary.equals( otherLibrary ) )
            System.out.println( "Objects are equal (this is correct)" );
        else
            System.out.println( "Objects are not equal (WRONG)" );

        // change some data in otherLibrary
        System.out.println( "\nUsing mutators to change myBooks data" );
        myBooks[0] = new Book("Web Bloopers", new Person("Jeff Johnson", 1962, false), 329, true);

        Library cavs = new Library(myBooks);
        // call toString
        System.out.println( "\ncavs:\n" + cavs );

        // test equals again
        if ( cavs.equals( myLibrary ) )
            System.out.println( "2nd equals test Objects are equal (WRONG)" );
        else
            System.out.println( "2nd equals test Objects are not equal (This is correct)" );

        System.out.println();

        // change some of the books in myBooks, change some author data

        myBooks[7].setTitle("Breaking Dawn");
        myBooks[7].setNumPages(756);
        king.setFirstName("Steve");
        king.setLastName("Kingdom");
        //
        System.out.println("myLibrary contents - check Stephen King and Twilight Data");
        System.out.println(myLibrary);

        // number of centers?
        int x = (myLibrary.countByAuthor("j.k. rowling"));
        System.out.println( "myLibrary has " + x + " books by J.K. Rowling (should be 3)");


        System.out.println();
        // test sort
        System.out.println("myLibrary sorted by title");
        Book [ ] sort = myLibrary.sort();
        for (int i = 0; i < sort.length; i++)
            System.out.println(sort[i]);

    }
}