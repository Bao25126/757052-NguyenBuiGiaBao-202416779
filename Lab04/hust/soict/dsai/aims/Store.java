package hust.soict.dsai.aims;

import hust.soict.dsai.aims.media.Media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media m) {
        if (m == null) return;
        if (itemsInStore.contains(m)) {
            System.out.println("Media already in store: " + m.getTitle());
            return;
        }
        itemsInStore.add(m);
        System.out.println("Added to store: " + m.getTitle());
    }

    public void removeMedia(Media m) {
        if (m == null) return;
        if (itemsInStore.remove(m)) System.out.println("Removed from store: " + m.getTitle());
        else System.out.println("Media not found in store: " + (m != null ? m.getTitle() : "null"));
    }

    public Media getMediaByTitle(String title) {
        for (Media m : itemsInStore) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    public void displayStore() {
        System.out.println("=== STORE ITEMS ===");
        if (itemsInStore.isEmpty()) {
            System.out.println("-- Store is empty --");
            return;
        }
        for (int i = 0; i < itemsInStore.size(); ++i) {
            System.out.println((i+1) + ". " + itemsInStore.get(i).toString());
        }
    }

    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }
}
