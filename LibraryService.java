package service;

import model.Book;
import model.Loan;
import model.Reader;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class LibraryService {

    private ArrayList<Reader> readers = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();
    private HashMap<String, Book> books = new HashMap<>();

    private int loanId = 1;

    public void addReader(Reader reader) {
        readers.add(reader);
    }

    public void addBook(String isbn, String title, String author) {

        if (books.containsKey(isbn)) {
            return;
        }

        books.put(isbn, new Book(isbn, title, author));
    }

    public void borrowBook(String isbn, int readerId) {

        Book book = books.get(isbn);

        if (book == null || !book.isAvailable()) {
            return;
        }

        book.setAvailable(false);
        book.setReaderId(readerId);

        loans.add(new Loan(
                loanId++,
                isbn,
                "BORROW",
                LocalDate.now().toString(),
                "Borrowed"
        ));
    }

    public void returnBook(String isbn) {

        Book book = books.get(isbn);

        if (book == null) {
            return;
        }

        book.setAvailable(true);
        book.setReaderId(0);

        loans.add(new Loan(
                loanId++,
                isbn,
                "RETURN",
                LocalDate.now().toString(),
                "Returned"
        ));
    }

    public void searchByAuthor(String author) {

        for (Book book : books.values()) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
            }
        }
    }

    public void getReaderBooks(int readerId) {

        for (Book book : books.values()) {

            if (book.getReaderId() == readerId) {
                System.out.println(book);
            }
        }
    }

    public void showBookHistory(String isbn) {

        for (Loan loan : loans) {

            if (loan.getIsbn().equals(isbn)) {
                System.out.println(loan);
            }
        }
    }

    public void showBorrowedBooks() {

        for (Book book : books.values()) {

            if (!book.isAvailable()) {
                System.out.println(book);
            }
        }
    }

    public void topReader() {

        int maxReaderId = -1;
        int maxCount = 0;

        for (Reader reader : readers) {

            int count = 0;

            for (Book book : books.values()) {

                if (book.getReaderId() == reader.getId()) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxReaderId = reader.getId();
            }
        }

        System.out.println(maxReaderId);
    }

    public void readersWithMoreThanNBooks(int n) {

        for (Reader reader : readers) {

            int count = 0;

            for (Book book : books.values()) {

                if (book.getReaderId() == reader.getId()) {
                    count++;
                }
            }

            if (count > n) {
                System.out.println(reader);
            }
        }
    }
}