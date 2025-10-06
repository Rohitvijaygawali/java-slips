    /*Write a simple currency converter, as shown in the figure. User can enter the amount of 
    "Singapore Dollars", "US Dollars", or "Euros", in floating-point number. The converted 
    values shall be displayed to 2 decimal places. Assume that 1 USD = 1.41 SGD, 
    1 USD = 0.92 Euro, 1 SGD = 0.65 Euro*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CurrencyConverter extends JFrame implements ActionListener {
    JTextField tSGD, tUSD, tEuro;
    JLabel lSGD, lUSD, lEuro;
    JButton bClear;

    CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(350, 250);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lSGD = new JLabel("Singapore Dollars (SGD): ");
        lUSD = new JLabel("US Dollars (USD): ");
        lEuro = new JLabel("Euros (EUR): ");

        tSGD = new JTextField(15);
        tUSD = new JTextField(15);
        tEuro = new JTextField(15);

        bClear = new JButton("Clear");

        add(lSGD); add(tSGD);
        add(lUSD); add(tUSD);
        add(lEuro); add(tEuro);
        add(bClear);

        tSGD.addActionListener(this);
        tUSD.addActionListener(this);
        tEuro.addActionListener(this);
        bClear.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == tSGD) {
                double sd = Double.parseDouble(tSGD.getText());
                double usd = sd / 1.41;  // SGD -> USD
                double euro = sd * 0.65; // SGD -> Euro
                tUSD.setText(String.format("%.2f", usd));
                tEuro.setText(String.format("%.2f", euro));
            } else if (e.getSource() == tUSD) {
                double usd = Double.parseDouble(tUSD.getText());
                double sd = usd * 1.41;  // USD -> SGD
                double euro = usd * 0.92; // USD -> Euro
                tSGD.setText(String.format("%.2f", sd));
                tEuro.setText(String.format("%.2f", euro));
            } else if (e.getSource() == tEuro) {
                double euro = Double.parseDouble(tEuro.getText());
                double sd = euro / 0.65;  // Euro -> SGD
                double usd = euro / 0.92; // Euro -> USD
                tSGD.setText(String.format("%.2f", sd));
                tUSD.setText(String.format("%.2f", usd));
            } else if (e.getSource() == bClear) {
                tSGD.setText("");
                tUSD.setText("");
                tEuro.setText("");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

class slip23q2 {
    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
