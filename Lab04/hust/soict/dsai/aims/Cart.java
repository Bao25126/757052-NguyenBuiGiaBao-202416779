package hust.soict.dsai.aims;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {
    private ArrayList<Media> itemsOrdered = new ArrayList<>();
    private static final int MAX_ORDERED = 20;

    public boolean addMedia(Media m) {
        if (m == null) return false;
        if (itemsOrdered.size() >= MAX_ORDERED) {
            System.out.println("Cart is full.");
            return false;
        }
        if (itemsOrdered.contains(m)) {
            System.out.println("Media already in cart: " + m.getTitle());
            return false;
        }
        itemsOrdered.add(m);
        System.out.println("Added to cart: " + m.getTitle());
        return true;
    }

    public boolean removeMedia(Media m) {
        if (m == null) return false;
        boolean removed = itemsOrdered.remove(m);
        if (removed) System.out.println("Removed from cart: " + m.getTitle());
        else System.out.println("Media not found in cart: " + m.getTitle());
        return removed;
    }

    public float totalCost() {
        float sum = 0f;
        for (Media m : itemsOrdered) sum += m.getCost();
        return sum;
    }

    public void printCart() {
        System.out.println("=== CART CONTENT ===");
        if (itemsOrdered.isEmpty()) {
            System.out.println("-- Cart is empty --");
            return;
        }
        for (int i = 0; i < itemsOrdered.size(); ++i) {
            Media m = itemsOrdered.get(i);
            System.out.println((i+1) + ". " + m.toString());
        }
        System.out.printf("Total cost: %.2f\n", totalCost());
    }

    public List<Media> getItemsOrdered() {
        return Collections.unmodifiableList(itemsOrdered);
    }

    public void sortByTitleThenCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
        System.out.println("Sorted by title then cost (desc).");
    }

    public void sortByCostThenTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
        System.out.println("Sorted by cost then title.");
    }

    public void filterById(int id) {
        boolean found = false;
        for (Media m : itemsOrdered) {
            if (m.getId() == id) {
                System.out.println(m.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No media with id = " + id);
    }

    public void filterByTitle(String title) {
        boolean found = false;
        for (Media m : itemsOrdered) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                System.out.println(m.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No media with title = " + title);
    }

    public void playMedia(String title) {
        for (Media m : itemsOrdered) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                if (m instanceof Playable) {
                    ((Playable) m).play();
                } else {
                    System.out.println("Media is not playable: " + title);
                }
                return;
            }
        }
        System.out.println("No media found with title: " + title);
    }

    public void placeOrder() {
        if (itemsOrdered.isEmpty()) {
            System.out.println("Cart is empty. No order placed.");
            return;
        }
        System.out.printf("Order placed. Total: %.2f\n", totalCost());
        itemsOrdered.clear();
    }
}
