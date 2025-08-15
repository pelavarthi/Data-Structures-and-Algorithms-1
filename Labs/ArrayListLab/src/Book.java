public class Book {
    private int pages = 0;
    public Book(int numPages){
        pages = numPages;
    }

    public void setPages(int numPages){
        pages = numPages;
    }

    public static void main(String[] args){
        Book GreatGatsby = new Book(208);
        Book ToKillAMockingBird = new Book(336);

        // NOTE: if using these examples, uncomment out each one one at a time, not together. 

//        // EX 1.
//        GreatGatsby = ToKillAMockingBird;  // both of these names now REFER to the same ADDRESS
//        GreatGatsby.setPages(5);
//        System.out.println(ToKillAMockingBird.pages); // what will this output?

//        // Ex 2
//        Book[] myBookShelf = new Book[3];
//        System.out.println(myBookShelf[0]); // What is printed here?

//        // Ex. 3
//        Book[] bookShelf1 =  new Book[3];
//        Book[] bookShelf2 = new Book[bookShelf1.length];
//        bookShelf1[0] = GreatGatsby;
//        bookShelf1[1] = ToKillAMockingBird;
//        for(int i = 0; i< bookShelf1.length; i++){
//            bookShelf2[i] = bookShelf1[i];
//        }
//        bookShelf1[0].setPages(999);
//        System.out.println(bookShelf2[0].pages); // What is printed here?


    }
}
