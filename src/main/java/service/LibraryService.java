package service;

import dao.BookDAO;
import dao.BorrowingDAO;
import dao.MemberDAO;
import model.Book;
import model.Member;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class LibraryService {
    private final Map<String, Book> books;
    private final Map<Integer, Member> members;
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final BorrowingDAO borrowingDAO;

    private static LibraryService instance;

    private LibraryService() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
        this.bookDAO = new BookDAO();
        this.memberDAO = new MemberDAO();
        this.borrowingDAO = new BorrowingDAO();
    }

    public static synchronized LibraryService getInstance() {
        if (instance == null) {
            instance = new LibraryService();
        }
        return instance;
    }

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
        bookDAO.insertBook(book);
        System.out.println("Added book: " + book.getTitle());
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        memberDAO.insertMember(member);
        System.out.println("Added member: " + member.getName());
    }

    public void listAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                System.out.println(book.getIsbn() + " - " + book.getTitle() + " by " + book.getAuthor());
            }
        }
        System.out.println("-----------------------\n");
    }

    public synchronized void borrowBook(int memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member == null) {
            System.out.println(Thread.currentThread().getName() + " - Member ID " + memberId + " not found.");
            return;
        }
        if (book == null) {
            System.out.println(Thread.currentThread().getName() + " - Book ISBN " + isbn + " not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println(Thread.currentThread().getName() + " - Failed to borrow. Book '" + book.getTitle() + "' is currently unavailable.");
            return;
        }

        if (member.getBorrowedBooks().size() >= 5) {
            System.out.println(Thread.currentThread().getName() + " - Failed to borrow. Member '" + member.getName() + "' has reached the 5-book borrowing limit.");
            return;
        }

        // Proceed to borrow
        book.setAvailable(false);
        member.getBorrowedBooks().add(book);

        // Update Database
        bookDAO.updateAvailability(isbn, false);
        borrowingDAO.recordBorrow(memberId, isbn, LocalDate.now());

        System.out.println(Thread.currentThread().getName() + " - Success: '" + member.getName() + "' borrowed '" + book.getTitle() + "'.");
    }

    public synchronized void returnBook(int memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid member or book.");
            return;
        }

        if (member.getBorrowedBooks().remove(book)) {
            book.setAvailable(true);
            
            // Update Database
            bookDAO.updateAvailability(isbn, true);
            borrowingDAO.recordReturn(memberId, isbn, LocalDate.now());
            
            System.out.println("Success: '" + member.getName() + "' returned '" + book.getTitle() + "'.");
        } else {
            System.out.println("Failed to return. '" + member.getName() + "' did not borrow '" + book.getTitle() + "'.");
        }
    }
}
