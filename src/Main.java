import controller.LibraryManager;
import model.Book;
import model.LibraryItem;
import model.Magazine; // Add this line
import model.Journal;  // Add this line
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    LibraryManager manager = new LibraryManager();
    Scanner input = new Scanner(System.in);
    boolean running = true;

    // Let's add one book automatically so the library isn't empty
    manager.addItem(new Book("B001", "CSC 202 PDF", "Dr. Tech", 2024, "123-456"));
    manager.addItem(new Magazine("M001", "Java Project", "Various", 2024, 42));
    manager.addItem(new Journal("J001", "Nature Science", "Scientific Panel", 2023, "Vol 5"));

    System.out.println("Welcome to the Library System!");

    while (running) {
      System.out.println("\n--- MENU ---");
      System.out.println("1. View All Items");
      System.out.println("2. Borrow an Item");
      System.out.println("3. Exit");
      System.out.print("Choose an option: ");

      int choice = input.nextInt();
      input.nextLine(); // Cleans the memory after typing a number

      if (choice == 1) {
        System.out.println("\n--- Library Inventory ---");
        for (LibraryItem item : manager.getItems()) {
          System.out.println(item.getItemType() + ": " + item.getTitle());
        }
      } else if (choice == 2) {
        System.out.print("Enter the title to borrow: ");
        String title = input.nextLine();
        manager.borrowItem(title);
      } else if (choice == 3) {
        running = false;
        System.out.println("Goodbye!");
      } else {
        System.out.println("Invalid choice, try again.");
      }
    }
  }
}