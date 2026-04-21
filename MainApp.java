import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        while (true) {

            // Main Menu
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                // Add Book
                case 1:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    dao.addBook(new Book(title, author, qty, price));
                    break;

                // View Books
                case 2:
                    dao.viewBooks();
                    break;

                // Update Book
                case 3:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();

                    dao.updateBook(id, newQty);
                    break;

                // Delete Book
                case 4:
                    System.out.print("Book ID: ");
                    int delId = sc.nextInt();

                    dao.deleteBook(delId);
                    break;

                // Search Book
                case 5:
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String search = sc.nextLine();

                    dao.searchBook(search);
                    break;

                // Exit
                case 6:
                    System.exit(0);
                    break;

                // Invalid Choice
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}