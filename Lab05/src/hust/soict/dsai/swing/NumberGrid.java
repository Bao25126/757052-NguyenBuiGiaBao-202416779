package hust.soict.dsai.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NumberGrid extends JFrame {
    private JTextField tfDisplay;

    public NumberGrid() {
        super("Number Grid");
        tfDisplay = new JTextField();
        tfDisplay.setEditable(false);
        add(tfDisplay, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4,3,5,5));
        String[] labels = {"1","2","3","4","5","6","7","8","9","DEL","0","C"};
        for(String s : labels) {
            JButton b = new JButton(s);
            b.addActionListener(e -> handleButton(((JButton)e.getSource()).getText()));
            panel.add(b);
        }
        add(panel, BorderLayout.CENTER);

        setSize(300,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void handleButton(String text) {
        if ("DEL".equals(text)) {
            String cur = tfDisplay.getText();
            if (cur.length() > 0) tfDisplay.setText(cur.substring(0, cur.length()-1));
        } else if ("C".equals(text)) {
            tfDisplay.setText("");
        } else {
            tfDisplay.setText(tfDisplay.getText() + text);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumberGrid());
    }
}
