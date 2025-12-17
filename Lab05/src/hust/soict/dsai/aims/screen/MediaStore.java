package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.Media;

import javax.swing.*;
import java.awt.*;

public class MediaStore extends JPanel {
    public MediaStore(Media media) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        JLabel cost = new JLabel(media.getCost() + " $");

        JButton addToCart = new JButton("Add to cart");

        add(title);
        add(cost);
        add(addToCart);
    }
}
