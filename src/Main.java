import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Böcker (index motsvarar varandra)
        ArrayList<String> bookTitles = new ArrayList<>();
        ArrayList<String> bookAuthors = new ArrayList<>();
        ArrayList<String> bookISBN = new ArrayList<>();
        ArrayList<Boolean> bookAvailable = new ArrayList<>(); // true = tillgänglig

        // Lån (index motsvarar varandra)
        ArrayList<String> borrowerNames = new ArrayList<>();
        ArrayList<String> borrowedBooks = new ArrayList<>(); // ISBN för lånad bok

        // Användare (index motsvarar varandra)
        ArrayList<String> userNames = new ArrayList<>();
        ArrayList<String> phoneNumbers = new ArrayList<>();

        // Fördefinierade böcker
        bookTitles.add("Harry Potter");
        bookTitles.add("Sagan om ringen");
        bookTitles.add("1984");
        bookAuthors.add("J.K. Rowling");
        bookAuthors.add("Tolkien");
        bookAuthors.add("Orwell");
        bookISBN.add("111");
        bookISBN.add("222");
        bookISBN.add("333");
        bookAvailable.add(true);
        bookAvailable.add(true);
        bookAvailable.add(false); // 1984 är utlånad

        // Fördefinierade användare
        userNames.add("Anna");
        userNames.add("Erik");
        phoneNumbers.add("070-1234567");
        phoneNumbers.add("070-7654321");

        // Fördefinierat lån
        borrowerNames.add("Anna");
        borrowedBooks.add("333"); // Anna har lånat 1984


        // Initiera listor och testdata här...
        while (true) {
            System.out.println("\n=== BIBLIOTEKSSYSTEM ===");
            System.out.println("1. Visa alla böcker");
            System.out.println("2. Lägg till bok");
            System.out.println("3. Låna bok");
            System.out.println("4. Återlämna bok");
            System.out.println("5. Visa statistik");
            System.out.println("0. Avsluta");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Rensa newline

            if (choice == 0)
                break;

            switch (choice) {
                case 1:
                    displayAllBooks(bookTitles, bookAuthors, bookISBN);
                    break;
                case 2:
                    System.out.print("Titel: ");
                    String title = scanner.nextLine();
                    System.out.print("Författare: ");
                    String author = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    addBook(bookTitles, bookAuthors, bookISBN, title, author, isbn);
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
            }
        }
    }

    // Bokhantering
    public static void addBook(ArrayList<String> titles, ArrayList<String> authors, ArrayList<String> bookISBNs, String title, String author, String isbnNumber) {
        titles.add(title);
        authors.add(author);
        bookISBNs.add(isbnNumber);
        System.out.printf("Added %s - %s (%s)\n", title, author, isbnNumber);
    }

    public static void displayAllBooks(ArrayList<String> titles, ArrayList<String> authors, ArrayList<String> bookISBNs) {
        System.out.println("All registered books:");
        for (int i = 0; i < titles.size(); i++)
            System.out.printf("%d. %s - %s (%s)\n", i + 1, titles.get(i), authors.get(i), bookISBNs.get(i));
    }

    public static int searchBook(ArrayList<String> titles, ArrayList<String> authors, String searchTerm) {
        for (int i = 0; i < titles.size(); i++)
            if (titles.get(i).equals(searchTerm) || authors.get(i).equals(searchTerm))
                return i;

        return -1;
    }

    // Lånesystem
    public static boolean borrowBook(ArrayList<String> bookISBNs, ArrayList<Boolean> available, ArrayList<String> borrowers, ArrayList<String> borrowedBooks, int bookIndex, String borrowerName) {

    }

    public static boolean returnBook(ArrayList<Boolean> available, ArrayList<String> borrowers, ArrayList<String> borrowedBooks, String isbnNumber) {

    }

    public static void displayBorrowedBooks(ArrayList<String> borrowers, ArrayList<String> borrowedBooks) {

    }

    // Användarhantering
    public static void registerUser(
            ArrayList<String> userNames,
            ArrayList<String> phoneNumbers,
            String newUserName,
            String newUserPhoneNumber
    ) {
        userNames.add(newUserName);
        phoneNumbers.add(newUserPhoneNumber);
        System.out.printf("Registered new user as %s (%s)!", newUserName, newUserPhoneNumber);
    }

    public static void displayAllUsers(ArrayList<String> userNames, ArrayList<String> phoneNumbers) {
        for (int i = 0; i < userNames.size(); i++)
            System.out.printf("%s - %s", userNames.get(i), phoneNumbers.get(i));
    }

    public static int searchUser(ArrayList<String> userNames, String search) {
        for (int i = 0; i < userNames.size(); i++)
            if (userNames.get(i).equals(search))
                return i;

        return -1;
    }

    // Enkla Rapporter
    public static int countAvailableBooks(ArrayList<Boolean> available) {

    }

    public static int countBorrowedBooks(ArrayList<Boolean> available) {

    }

    public static void displayLibraryStatistics(ArrayList<String> titles, ArrayList<Boolean> available, ArrayList<String> userNames) {

    }

    // Meny och Integration
    public static void displayMainMenu() {

    }

    public static void displayBookMenu() {

    }

    public static void displayLoanMenu() {

    }
}
