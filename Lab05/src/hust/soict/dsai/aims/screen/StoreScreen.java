package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class StoreScreen extends JFrame {

    private Store store;

    public StoreScreen(Store store) {
        this.store = store;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        JPanel north = new JPanel();
        north.add(new JLabel("AIMS Store"));
        cp.add(north, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new GridLayout(0, 3, 5, 5));
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem viewCart = new JMenuItem("View Cart");

        viewCart.addActionListener(e -> new CartScreen());

        menu.add(viewCart);
        menuBar.add(menu);
        setJMenuBar(menuBar);


        for (Media media : store.getItems()) {
            MediaStore ms = new MediaStore(media);
            center.add(ms);
        }

        cp.add(center, BorderLayout.CENTER);

        setTitle("Store");
        setSize(800, 600);
        setVisible(true);
    }
}
