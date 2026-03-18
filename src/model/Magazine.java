package model;

// Notice "implements Borrowable" - this allows magazines to be checked out!
public class Magazine extends LibraryItem implements Borrowable {
    private int issueNumber;
    private boolean available = true;

    public Magazine(String id, String title, String author, int year, int issueNumber) {
        super(id, title, author, year);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getItemType() { return "Magazine"; }

    // Logic for the Borrowable interface
    @Override
    public void borrowItem() { this.available = false; }

    @Override
    public void returnItem() { this.available = true; }

    @Override
    public boolean isAvailable() { return available; }
}