package model;

public abstract class LibraryItem {
    private String id;
    private String title;
    private String author;
    private int year;

    public LibraryItem(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // These "Getters" allow Main.java to see the data
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getId() {
        return id;
    }

    public abstract String getItemType();
}