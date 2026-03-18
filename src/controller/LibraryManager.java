package controller;

import model.LibraryItem;
import model.Borrowable;
import java.util.ArrayList;

public class LibraryManager {
    private ArrayList<LibraryItem> libraryItems;

    public LibraryManager() {
        this.libraryItems = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        libraryItems.add(item);
    }

    // THIS IS THE MISSING PIECE!
    public ArrayList<LibraryItem> getItems() {
        return libraryItems;
    }

    public LibraryItem findItemByTitle(String title) {
        for (LibraryItem item : libraryItems) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }

    public void borrowItem(String title) {
        LibraryItem item = findItemByTitle(title);

        if (item == null) {
            System.out.println("Error: Item '" + title + "' not found.");
            return;
        }

        if (item instanceof Borrowable) {
            Borrowable b = (Borrowable) item;
            if (b.isAvailable()) {
                b.borrowItem();
                System.out.println("Success! You have borrowed: " + title);
            } else {
                System.out.println("Sorry, " + title + " is already checked out.");
            }
        } else {
            System.out.println("Note: This is a reference-only item and cannot be borrowed.");
        }
    }
}