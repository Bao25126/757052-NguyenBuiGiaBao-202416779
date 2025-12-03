package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class Book extends Media {

    private ArrayList<String> authors = new ArrayList<>();

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }

    public ArrayList<String> getAuthors() {
        return authors;
    }

    public void addAuthor(String authorName) {
        if (authorName == null || authorName.trim().isEmpty()) {
            System.out.println("Invalid author name.");
            return;
        }
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        } else {
            System.out.println("Author already exists: " + authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            System.out.println("Author not found: " + authorName);
        } else {
            authors.remove(authorName);
        }
    }

    @Override
    public String toString() {
        return "BOOK - " +
                "ID:" + getId() +
                " | Title:" + getTitle() +
                " | Category:" + getCategory() +
                " | Cost:" + getCost() +
                " | Authors:" + authors;
    }
}
