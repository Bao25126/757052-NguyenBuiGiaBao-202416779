package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 =
            new DigitalVideoDisc("The Lion King", "Animation", 87, 19.95f);
        DigitalVideoDisc dvd2 =
            new DigitalVideoDisc("Star Wars", "Sci-Fi", 124, 24.95f);
        DigitalVideoDisc dvd3 =
            new DigitalVideoDisc("Aladdin", "Adventure", 0, 18.99f);

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);

        new StoreScreen(store);
    }
}
