import model.Book;
import model.Member;
import service.LibraryService;
import threads.BorrowTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Rwanda National Digital Library (RNDL) System");
        System.out.println("Initializing Library Service...\n");
        LibraryService library = LibraryService.getInstance();

        // 1. Add Sample Books
        System.out.println("--- Adding Books ---");
        Book b1 = new Book("B001", "Java Concurrency in Practice", "Brian Goetz", 2006, true);
        Book b2 = new Book("B002", "Effective Java", "Joshua Bloch", 2018, true);
        Book b3 = new Book("B003", "Clean Code", "Robert C. Martin", 2008, true);
        Book b4 = new Book("B004", "Design Patterns", "Gang of Four", 1994, true);
        Book b5 = new Book("B005", "Spring Boot in Action", "Craig Walls", 2015, true);
        Book b6 = new Book("B006", "Head First Java", "Kathy Sierra", 2005, true);
        
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);
        library.addBook(b5);
        library.addBook(b6);

        // 2. Add Sample Members
        System.out.println("\n--- Adding Members ---");
        Member m1 = new Member(1, "Alice Smith");
        Member m2 = new Member(2, "Bob Jones");
        library.addMember(m1);
        library.addMember(m2);

        // 3. List Available Books
        library.listAvailableBooks();

        // 4. Show the 5-book borrowing limit
        System.out.println("--- Testing 5-Book Limit ---");
        library.borrowBook(1, "B001");
        library.borrowBook(1, "B002");
        library.borrowBook(1, "B003");
        library.borrowBook(1, "B004");
        library.borrowBook(1, "B005");
        // This one should fail due to limit
        library.borrowBook(1, "B006");

        // 5. Simulate concurrent borrowing using ExecutorService
        System.out.println("\n--- Simulating Concurrent Borrowing ---");
        Member m3 = new Member(3, "Charlie Brown");
        library.addMember(m3);
        
        ExecutorService executor = Executors.newFixedThreadPool(2);
        
        // Two threads (librarians) try to borrow the exact same book (B006) for two different members simultaneously
        BorrowTask task1 = new BorrowTask(library, 2, "B006");
        BorrowTask task2 = new BorrowTask(library, 3, "B006");

        executor.submit(task1);
        executor.submit(task2);

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 6. Return a book
        System.out.println("\n--- Returning a Book ---");
        library.returnBook(1, "B001");

        // 7. Show updated database records (or available books again)
        System.out.println("\n--- Final Available Books ---");
        library.listAvailableBooks();
    }
}
