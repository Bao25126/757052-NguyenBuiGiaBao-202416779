package hust.soict.dsai.aims;

import hust.soict.dsai.aims.media.*;

import java.util.Scanner;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedSampleData();
        showMenu();
        sc.close();
    }

    private static void seedSampleData() {
        // sample DVDs
        store.addMedia(new DigitalVideoDisc(1, "The Lion King", "Animation", 19.95f, 90, "Roger Allers"));
        store.addMedia(new DigitalVideoDisc(2, "Star Wars", "Sci-Fi", 24.99f, 121, "George Lucas"));

        // sample Books
        Book b1 = new Book(3, "Design Patterns", "Education", 45.0f);
        b1.addAuthor("Erich Gamma");
        b1.addAuthor("Richard Helm");
        store.addMedia(b1);

        // sample CD
        CompactDisc cd = new CompactDisc(4, "Hits", "Music", 12.5f, "Various Artists", "Various");
        cd.addTrack(new Track("Track 1", 180));
        cd.addTrack(new Track("Track 2", 200));
        store.addMedia(cd);
    }

    public static void showMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\nAIMS:");
            System.out.println("--------------------------------");
            System.out.println("1. View store");
            System.out.println("2. Update store");
            System.out.println("3. See current cart");
            System.out.println("0. Exit");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3 > ");
            choice = readInt();
            switch (choice) {
                case 1: viewStoreMenu(); break;
                case 2: updateStoreMenu(); break;
                case 3: cartMenu(); break;
                case 0: System.out.println("Exiting AIMS. Bye!"); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewStoreMenu() {
        int choice = -1;
        while (choice != 0) {
            store.displayStore();
            System.out.println("\nOptions:");
            System.out.println("--------------------------------");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4 > ");
            choice = readInt();
            switch (choice) {
                case 1: seeMediaDetailsMenu(); break;
                case 2: addMediaToCartFromStore(); break;
                case 3: playMediaFromStore(); break;
                case 4: cart.printCart(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void seeMediaDetailsMenu() {
        System.out.print("Enter title: ");
        String title = readLine();
        Media m = store.getMediaByTitle(title);
        if (m == null) {
            System.out.println("No media found with title: " + title);
            return;
        }
        System.out.println("=== MEDIA DETAILS ===");
        System.out.println(m.toString());

        int choice = -1;
        while (choice != 0) {
            System.out.println("\nOptions:");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            System.out.println("2. Play");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2 > ");
            choice = readInt();
            switch (choice) {
                case 1:
                    cart.addMedia(m);
                    System.out.println("Cart size: " + cart.getItemsOrdered().size());
                    break;
                case 2:
                    if (m instanceof Playable) ((Playable)m).play();
                    else System.out.println("This media is not playable.");
                    break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMediaToCartFromStore() {
        System.out.print("Enter title to add: ");
        String title = readLine();
        Media m = store.getMediaByTitle(title);
        if (m == null) System.out.println("No media with title: " + title);
        else cart.addMedia(m);
    }

    private static void playMediaFromStore() {
        System.out.print("Enter title to play: ");
        String title = readLine();
        Media m = store.getMediaByTitle(title);
        if (m == null) System.out.println("No media with title: " + title);
        else if (m instanceof Playable) ((Playable)m).play();
        else System.out.println("This media is not playable.");
    }

    private static void updateStoreMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\nOptions:");
            System.out.println("--------------------------------");
            System.out.println("1. Add a media to store");
            System.out.println("2. Remove a media from store");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2 > ");
            choice = readInt();
            switch (choice) {
                case 1: addMediaToStore(); break;
                case 2: removeMediaFromStore(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMediaToStore() {
        System.out.println("Choose media type: 1=DVD, 2=Book, 3=CD");
        int type = readInt();
        System.out.print("ID: "); int id = readInt();
        System.out.print("Title: "); String title = readLine();
        System.out.print("Category: "); String category = readLine();
        System.out.print("Cost: "); float cost = readFloat();
        switch (type) {
            case 1:
                System.out.print("Length: "); int len = readInt();
                System.out.print("Director: "); String dir = readLine();
                store.addMedia(new DigitalVideoDisc(id, title, category, cost, len, dir));
                break;
            case 2:
                Book b = new Book(id, title, category, cost);
                System.out.print("Authors (comma separated, or empty): "); 
                String s = readLine();
                if (!s.trim().isEmpty()) {
                    String[] arr = s.split(",");
                    for (String a : arr) b.addAuthor(a.trim());
                }
                store.addMedia(b);
                break;
            case 3:
                System.out.print("Artist: "); String artist = readLine();
                System.out.print("Director: "); String cdir = readLine();
                CompactDisc cd = new CompactDisc(id, title, category, cost, artist, cdir);
                System.out.println("Add tracks? y/n");
                String yn = readLine();
                while (yn.equalsIgnoreCase("y")) {
                    System.out.print("Track title: "); String ttitle = readLine();
                    System.out.print("Track length (int): "); int tlen = readInt();
                    cd.addTrack(new Track(ttitle, tlen));
                    System.out.println("Add another track? y/n");
                    yn = readLine();
                }
                store.addMedia(cd);
                break;
            default:
                System.out.println("Unknown type.");
        }
    }

    private static void removeMediaFromStore() {
        System.out.print("Enter title to remove: ");
        String title = readLine();
        Media m = store.getMediaByTitle(title);
        if (m == null) System.out.println("No media with title: " + title);
        else store.removeMedia(m);
    }

    private static void cartMenu() {
        int choice = -1;
        while (choice != 0) {
            cart.printCart();
            System.out.println("\nOptions:");
            System.out.println("--------------------------------");
            System.out.println("1. Filter medias in cart");
            System.out.println("2. Sort medias in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4-5 > ");
            choice = readInt();
            switch (choice) {
                case 1: filterCart(); break;
                case 2: sortCart(); break;
                case 3: removeMediaFromCart(); break;
                case 4: playMediaInCart(); break;
                case 5: cart.placeOrder(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void filterCart() {
        System.out.println("Filter by: 1=Id, 2=Title");
        int c = readInt();
        if (c == 1) {
            System.out.print("Enter id: "); int id = readInt();
            cart.filterById(id);
        } else if (c == 2) {
            System.out.print("Enter title: "); String title = readLine();
            cart.filterByTitle(title);
        } else System.out.println("Invalid.");
    }

    private static void sortCart() {
        System.out.println("Sort by: 1=Title then cost, 2=Cost then title");
        int c = readInt();
        if (c == 1) cart.sortByTitleThenCost();
        else if (c == 2) cart.sortByCostThenTitle();
        else System.out.println("Invalid.");
    }

    private static void removeMediaFromCart() {
        System.out.print("Enter title to remove: ");
        String title = readLine();
        Media m = findInCartByTitle(title);
        if (m == null) System.out.println("No media found.");
        else cart.removeMedia(m);
    }

    private static void playMediaInCart() {
        System.out.print("Enter title to play: ");
        String title = readLine();
        cart.playMedia(title);
    }

    private static Media findInCartByTitle(String title) {
        for (Media m : cart.getItemsOrdered()) if (m.getTitle().equalsIgnoreCase(title)) return m;
        return null;
    }

    // --- helpers for reading input safely ---
    private static int readInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Invalid integer. Try again: "); }
        }
    }
    private static float readFloat() {
        while (true) {
            try { return Float.parseFloat(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Invalid number. Try again: "); }
        }
    }
    private static String readLine() {
        return sc.nextLine().trim();
    }
}
