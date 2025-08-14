public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add Books
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Data Structures", "Robert Lafore"));
        library.addBook(new Book("Effective Java", "Joshua Bloch"));

        // Add Users
        library.addUser(new User(1, "Ram"));
        library.addUser(new User(2, "Krishna"));

        // Show books
        library.showBooks();

        // Issue a book
        library.issueBook("Java Basics", 1);

        // Try issuing the same book again
        library.issueBook("Java Basics", 2);

        // Return a book
        library.returnBook("Java Basics");

        // Show books after operations
        library.showBooks();
    }
}
