package hust.soict.dsai.swing;

import java.awt.*;
import java.awt.event.*;

public class AWTAccumulator extends Frame {
    private TextField tfInput;
    private TextField tfSum;
    private double sum = 0;

    public AWTAccumulator() {
        super("AWT Accumulator");
        setLayout(new GridLayout(2,2));
        add(new Label("Enter a number:"));
        tfInput = new TextField();
        add(tfInput);

        add(new Label("Sum:"));
        tfSum = new TextField("0");
        tfSum.setEditable(false);
        add(tfSum);

        tfInput.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double v = Double.parseDouble(tfInput.getText());
                    sum += v;
                    tfSum.setText(Double.toString(sum));
                    tfInput.setText("");
                } catch (NumberFormatException ex) {
                    tfInput.setText("");
                }
            }
        });

        setSize(300,120);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AWTAccumulator();
    }
}
