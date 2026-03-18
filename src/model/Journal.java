package model;

// Notice: No "implements Borrowable" here!
public class Journal extends LibraryItem {
    private String volume;

    public Journal(String id, String title, String author, int year, String volume) {
        super(id, title, author, year);
        this.volume = volume;
    }

    @Override
    public String getItemType() {
        return "Academic Journal (Reference Only)";
    }
}