package hust.soict.dsai.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingAccumulator extends JFrame {
    private JTextField tfInput, tfSum;
    private double sum = 0;

    public SwingAccumulator() {
        super("Swing Accumulator");
        setLayout(new GridLayout(2,2));
        add(new JLabel("Enter a number:"));
        tfInput = new JTextField();
        add(tfInput);
        add(new JLabel("Sum:"));
        tfSum = new JTextField("0");
        tfSum.setEditable(false);
        add(tfSum);

        tfInput.addActionListener(e -> {
            try {
                double v = Double.parseDouble(tfInput.getText());
                sum += v;
                tfSum.setText(Double.toString(sum));
                tfInput.setText("");
            } catch (NumberFormatException ex) {
                tfInput.setText("");
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320,140);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingAccumulator());
    }
}
