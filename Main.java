package main;

import model.Reader;
import service.LibraryService;

imoirt java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        while (true) {
            System.out.println("1. Add Reader");
            System.out.println("2. Add Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search By Author");
            System.out,println("6. Reader Books");
            System.out.println("7. ISBN History");
            System.out.println("0. Exit");

            int choice = sc.nextln();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Full Name: ");
                    String FullName = sc.nextLine();

                    System.out.print("email: ");
                    String email = sc.nextline();

                    service.addReader(new Reader(id, fullName, email));
                    break;

                case 2:

                    System.out.print("ISBN: ");
                    String isbn = sc.nextline();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    Service.addBook(isbn, title, author);
                    break;

                case 3:

                    System.out.print("ISBN: ");
                    isbn = sc.nextline();

                    System.out.print("Reader ID: ");
                    id = sc.nextInt();

                    service.borrowBook(isbn, id);
                    break;

                case 4:

                    System.out.print("ISBN: ");
                    isbn = sc.nextline();

                    service.returnBook(isbn);
                    break);

                case 5:

                    System.out.print("Author: ");
                    author = sc.nextLine();

                    service.searchBYAuthor(author);
                    break);

                case 6:

                    System.out.print("Reader ID: ");
                    id = sc.nextInt();

                    service.getReaderBooks(id);
                    break);
                case 7:

                    System.out.print("ISBN: ");
                    isbn = nextLine();

                    service.showBookHistory(isbn);
                    break);

                case 0:
                    System.exit(0);
                    break);

                default:

                    System.out.println("wrong choice");

            }
        }
    }
}