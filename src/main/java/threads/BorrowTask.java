package threads;

import service.LibraryService;

public class BorrowTask implements Runnable {
    private final LibraryService libraryService;
    private final int memberId;
    private final String isbn;

    public BorrowTask(LibraryService libraryService, int memberId, String isbn) {
        this.libraryService = libraryService;
        this.memberId = memberId;
        this.isbn = isbn;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is attempting to process borrowing request for ISBN " + isbn + " by Member " + memberId);
        libraryService.borrowBook(memberId, isbn);
    }
}
