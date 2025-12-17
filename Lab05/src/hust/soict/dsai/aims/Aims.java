package hust.soict.dsai.aims;

import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.screen.StoreScreen;
import hust.soict.dsai.aims.store.Store;

public class Aims {
    public static void main(String[] args) {
        Store store = new Store();

        store.addMedia(new DigitalVideoDisc("Avatar", "Sci-fi", 19.99f));
        store.addMedia(new DigitalVideoDisc("Titanic", "Drama", 15.5f));
        store.addMedia(new DigitalVideoDisc("Inception", "Action", 18.0f));

        new StoreScreen(store);
    }
}
