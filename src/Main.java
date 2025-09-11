import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Böcker (index motsvarar varandra)
        ArrayList<String> libBookTitles = new ArrayList<>();
        ArrayList<String> libBookAuthors = new ArrayList<>();
        ArrayList<String> libBookISBNs = new ArrayList<>();
        ArrayList<Boolean> libBookAvailable = new ArrayList<>(); // true = available

        // Lån (index motsvarar varandra)
        ArrayList<String> borrowerNames = new ArrayList<>();
        ArrayList<String> borrowedBooks = new ArrayList<>(); // ISBN for borrowed book

        // Användare (index motsvarar varandra)
        ArrayList<String> registeredUserNames = new ArrayList<>();
        ArrayList<String> registeredUserPhoneNumbers = new ArrayList<>();

        // Fördefinierade böcker
        libBookTitles.add("Harry Potter");
        libBookAuthors.add("J.K. Rowling");
        libBookISBNs.add("111");
        libBookAvailable.add(true);

        libBookTitles.add("Sagan om ringen");
        libBookAuthors.add("Tolkien");
        libBookISBNs.add("222");
        libBookAvailable.add(true);

        libBookTitles.add("1984");
        libBookAuthors.add("Orwell");
        libBookISBNs.add("333");
        libBookAvailable.add(false); // 1984 is currently borrowed

        // Fördefinierade användare
        registeredUserNames.add("Anna");
        registeredUserPhoneNumbers.add("070-1234567");

        registeredUserNames.add("Erik");
        registeredUserPhoneNumbers.add("070-7654321");

        // Fördefinierat lån
        borrowerNames.add("Anna");
        borrowedBooks.add("333"); // Anna has borrowed "1984"

        while (true) {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. Show all books");
            System.out.println("2. Add book");
            System.out.println("3. Borrow book");
            System.out.println("4. Return book");
            System.out.println("5. Show borrowed books");
            System.out.println("6. Register new user");
            System.out.println("7. Show all registered users");
            System.out.println("8. Search user");
            System.out.println("9. Search book");
            System.out.println("10. Show library statistics");
            System.out.println("0. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Takes care of trailing newline form nextInt()

            if (choice == 0)
                break;

            boolean success;
            String title, author, isbn, borrowerName, borrowedISBN, name, phoneNumber, search;

            switch (choice) {
                case 1: // Show all books
                    displayAllBooks(libBookTitles, libBookAuthors, libBookISBNs);
                    break;
                case 2: // Add book
                    System.out.print("Titel: ");
                    title = scanner.nextLine();
                    System.out.print("Author: ");
                    author = scanner.nextLine();
                    System.out.print("ISBN: ");
                    isbn = scanner.nextLine();
                    addBook(libBookTitles, libBookAuthors, libBookISBNs, title, author, isbn);
                    libBookAvailable.add(true); // Newly added book is always available
                    break;
                case 3: // Borrow book
                    System.out.print("Your name: ");
                    borrowerName = scanner.nextLine();
                    if (!registeredUserNames.contains(borrowerName)) {
                        System.out.println("Please register as a user before borrowing!");
                        break;
                    }

                    System.out.print("ISBN: ");
                    borrowedISBN = scanner.nextLine();
                    if (!libBookISBNs.contains(borrowedISBN)) {
                        System.out.printf("No book with ISBN: %s exists.", borrowedISBN);
                        break;
                    }

                    success = borrowBook(
                            libBookISBNs,
                            libBookAvailable,
                            borrowerNames,
                            borrowedBooks,
                            libBookISBNs.indexOf(borrowedISBN),
                            borrowerName
                    );
                    if (success)
                        System.out.println("Book successfully borrowed!");
                    else
                        System.out.println("Error! Unable to borrow book!");
                    break;
                case 4: // Return book
                    System.out.print("ISBN of book being returned: ");
                    borrowedISBN = scanner.nextLine();
                    success = returnBook(libBookISBNs, libBookAvailable, borrowerNames, borrowedBooks, borrowedISBN);
                    if (success)
                        System.out.println("Book successfully returned!");
                    else
                        System.out.println("Error! Unable to return book!");
                    break;
                case 5: // Show borrowed books
                    displayBorrowedBooks(borrowerNames, borrowedBooks);
                    break;
                case 6: // Register new user
                    System.out.print("Your name: ");
                    name = scanner.nextLine();
                    System.out.print("Your phone number: ");
                    phoneNumber = scanner.nextLine();
                    registerUser(registeredUserNames, registeredUserPhoneNumbers, name, phoneNumber);
                    break;
                case 7: // Show all registered users
                    displayAllUsers(registeredUserNames, registeredUserPhoneNumbers);
                    break;
                case 8: // Search user
                    System.out.print("Search user: ");
                    search = scanner.nextLine();
                    searchUser(registeredUserNames, search);
                    break;
                case 9: // Search book
                    System.out.print("Search book: ");
                    search = scanner.nextLine();
                    searchBook(libBookTitles,libBookAuthors, search);
                    break;
                case 10: // Show statistics
                    displayLibraryStatistics(libBookTitles, libBookAvailable, registeredUserNames);
                    break;
                // TODO: Add more menu options (optional)
            }
        }
    }

    // Bokhantering
    public static void addBook(
            ArrayList<String> titles,
            ArrayList<String> authors,
            ArrayList<String> bookISBNs,
            String title,
            String author,
            String isbnNumber
    ) {
        titles.add(title);
        authors.add(author);
        bookISBNs.add(isbnNumber);
        System.out.printf("Added %s - %s (%s)\n", title, author, isbnNumber);
    }

    public static void displayAllBooks(
            ArrayList<String> titles,
            ArrayList<String> authors,
            ArrayList<String> bookISBNs
    ) {
        System.out.println("All registered books:");
        for (int i = 0; i < titles.size(); i++)
            System.out.printf("%d. %s - %s (%s)\n", i + 1, titles.get(i), authors.get(i), bookISBNs.get(i));
    }

    public static void searchBook(ArrayList<String> titles, ArrayList<String> authors, String searchTerm) {
        System.out.printf("Book(s) and author(s) matching search term \"%s\":\n", searchTerm);
        for (int i = 0; i < titles.size(); i++)
            if (titles.get(i).contains(searchTerm) || authors.get(i).contains(searchTerm))
                System.out.printf("%s by %s\n", titles.get(i), authors.get(i));
    }

    // Lånesystem
    public static boolean borrowBook(
            ArrayList<String> bookISBNs,
            ArrayList<Boolean> available,
            ArrayList<String> borrowers,
            ArrayList<String> borrowedBooks,
            int bookIndex,
            String borrowerName
    ) {
        if (!available.get(bookIndex)) // Cannot return a book that is unavailable
            return false;
        else {
            borrowers.add(borrowerName);
            borrowedBooks.add(bookISBNs.get(bookIndex));
            available.set(bookIndex, false);
            return true;
        }
    }

    public static boolean returnBook(
            ArrayList<String> bookISBNs,
            ArrayList<Boolean> available,
            ArrayList<String> borrowers, // name
            ArrayList<String> borrowedBooks, // isbn
            String isbnNumber
    ) {
        if (available.get(bookISBNs.indexOf(isbnNumber))) // Cannot return a book that is available
            return false;
        else {
            int borrowerIndex = borrowedBooks.indexOf(isbnNumber);
            borrowers.remove(borrowerIndex);
            borrowedBooks.remove(borrowerIndex);
            available.set(bookISBNs.indexOf(isbnNumber), true);
            return true;
        }
    }

    public static void displayBorrowedBooks(ArrayList<String> borrowers, ArrayList<String> borrowedBooks) {
        for (int i = 0; i < borrowedBooks.size(); i++) {
            System.out.printf("Book with ISBN: %s is borrowed by %s\n", borrowedBooks.get(i), borrowers.get(i));
        }
    }

    // Användarhantering
    public static void registerUser(
            ArrayList<String> userNames,
            ArrayList<String> phoneNumbers,
            String newUserName,
            String newUserPhoneNumber
    ) {
        if (userNames.contains(newUserName)) {
            System.out.printf("Error! %s is already registered!", newUserName);
            return;
        }
        userNames.add(newUserName);
        phoneNumbers.add(newUserPhoneNumber);
        System.out.printf("Registered new user as %s (%s)!", newUserName, newUserPhoneNumber);
    }

    public static void displayAllUsers(ArrayList<String> userNames, ArrayList<String> phoneNumbers) {
        for (int i = 0; i < userNames.size(); i++)
            System.out.printf("%s - %s\n", userNames.get(i), phoneNumbers.get(i));
    }

    public static void searchUser(ArrayList<String> userNames, String search) {
        System.out.printf("User(s) matching search term \"%s\":\n", search);
        for (int i = 0; i < userNames.size(); i++)
            if (userNames.get(i).contains(search))
                System.out.printf("%s\n", userNames.get(i));
    }

    // Enkla Rapporter
    public static int countAvailableBooks(ArrayList<Boolean> available) {
        int availableBooksCount = 0;
        for (boolean b : available)
            if (b)
                availableBooksCount++;
        return availableBooksCount;
    }

    public static int countBorrowedBooks(ArrayList<Boolean> available) {
        int borrowedBooksCount = 0;
        for (boolean b : available)
            if (!b)
                borrowedBooksCount++;
        return borrowedBooksCount;
    }

    public static void displayLibraryStatistics(
            ArrayList<String> titles,
            ArrayList<Boolean> available,
            ArrayList<String> userNames
    ) {
        System.out.println("\nBooks in registry:");
        for (int i = 0; i < titles.size(); i++) {
            boolean bookAvailable = available.get(i);
            if (bookAvailable)
                System.out.printf("%d. %s (Available)\n", i + 1, titles.get(i));
            else
                System.out.printf("%d. %s (Borrowed)\n", i + 1, titles.get(i));
        }
        System.out.printf(
                "%d out of %d book(s) available.\n",
                countAvailableBooks(available),
                countAvailableBooks(available) + countBorrowedBooks(available)
        );
        System.out.println("\nRegistered users:");
        for (int i = 0; i < userNames.size(); i++)
            System.out.printf("%d. %s\n", i + 1, userNames.get(i));
    }

    // Meny och Integration
    public static void displayMainMenu() {

    }

    public static void displayBookMenu() {

    }

    public static void displayLoanMenu() {

    }
}
