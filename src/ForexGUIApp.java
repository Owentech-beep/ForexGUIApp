import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ForexGUIApp {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Owen_SMC FOREX Calculator");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8, 2, 10, 10));

        // Labels & Fields
        JLabel balanceLabel = new JLabel("Account Balance:");
        JTextField balanceField = new JTextField();

        JLabel riskLabel = new JLabel("Risk %:");
        JTextField riskField = new JTextField();

        JLabel stopLossLabel = new JLabel("Stop Loss (pips):");
        JTextField stopLossField = new JTextField();

        JLabel lotSizeLabel = new JLabel("Lot Size:");
        JTextField lotSizeField = new JTextField();

        JLabel pipsLabel = new JLabel("Pips:");
        JTextField pipsField = new JTextField();

        JLabel resultLabel = new JLabel("Result:");
        JTextField resultField = new JTextField();
        resultField.setEditable(false);

        // Buttons
        JButton lotButton = new JButton("Calculate Lot Size");
        JButton profitButton = new JButton("Calculate Profit/Loss");

        // 🔹 Lot Size Logic
        lotButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double balance = Double.parseDouble(balanceField.getText());
                    double risk = Double.parseDouble(riskField.getText());
                    double stopLoss = Double.parseDouble(stopLossField.getText());

                    double riskAmount = balance * (risk / 100);
                    double lotSize = riskAmount / (stopLoss * 10);

                    resultField.setText("Lot Size: " + String.format("%.2f", lotSize));

                } catch (Exception ex) {
                    resultField.setText("Invalid input");
                }
            }
        });

        // 🔹 Profit/Loss Logic
        profitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double lotSize = Double.parseDouble(lotSizeField.getText());
                    double pips = Double.parseDouble(pipsField.getText());

                    double profit = lotSize * pips * 10;

                    resultField.setText("Profit/Loss: $" + String.format("%.2f", profit));

                } catch (Exception ex) {
                    resultField.setText("Invalid input");
                }
            }
        });

        // Add components
        frame.add(balanceLabel);
        frame.add(balanceField);

        frame.add(riskLabel);
        frame.add(riskField);

        frame.add(stopLossLabel);
        frame.add(stopLossField);

        frame.add(lotSizeLabel);
        frame.add(lotSizeField);

        frame.add(pipsLabel);
        frame.add(pipsField);

        frame.add(lotButton);
        frame.add(profitButton);

        frame.add(resultLabel);
        frame.add(resultField);

        frame.setVisible(true);
    }
}