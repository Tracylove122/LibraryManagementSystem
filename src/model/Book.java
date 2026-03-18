//package model;
//
//// "extends LibraryItem" means a Book is a type of LibraryItem
//public class Book extends LibraryItem {
//    private String isbn;
//
//    public Book(String id, String title, String author, int year, String isbn) {
//        // 'super' sends the id, title, author, and year to the parent LibraryItem
//        super(id, title, author, year);
//        this.isbn = isbn;
//    }
//
//    @Override
//    public String getItemType() {
//        return "Book";
//    }
//
//    public String getIsbn() {
//        return isbn;
//    }
//}
package model;

public class Book extends LibraryItem implements Borrowable {
    private String isbn;
    private boolean available = true;

    public Book(String id, String title, String author, int year, String isbn) {
        super(id, title, author, year);
        this.isbn = isbn;
    }

    @Override
    public String getItemType() { return "Book"; }

    @Override
    public void borrowItem() { this.available = false; }

    @Override
    public void returnItem() { this.available = true; }

    @Override
    public boolean isAvailable() { return available; }
}