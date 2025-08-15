public class Test {
    public static void main(String[] args) {
        // Create a Person object
        Person originalAuthor = new Person("J.K. Rowling");

        // Create a Book object with the original author
        Book book = new Book("Harry Potter", originalAuthor, 400, true);

        // Modify the original author's name
        originalAuthor.setFirstName("George Orwell");

        // Check if the book's author is still "J.K. Rowling"
        System.out.println("Book author: " + book.getAuthor().getName()); // Should print "J.K. Rowling"
        System.out.println("Original author: " + originalAuthor.getName()); // Should print "George Orwell"

        // Verify that the book's author is not affected by changes to the original author
        if (!book.getAuthor().getName().equals("J.K. Rowling")) {
            System.out.println("Test Failed: Book's author was affected by changes to the original author.");
        } else {
            System.out.println("Test Passed: Book's author is independent of the original author.");
        }
    }
}