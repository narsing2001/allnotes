import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import javax.imageio.ImageIO;

public class FakePaymentUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Fake Payment Gateway");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));
            frame.getContentPane().setBackground(new Color(240, 248, 255));

            // ===== Top Panel (QR Display) =====
            JPanel qrPanel = new JPanel(new BorderLayout());
            qrPanel.setBackground(new Color(240, 248, 255));

            JLabel qrLabel = new JLabel();
            qrLabel.setHorizontalAlignment(JLabel.CENTER);
            qrLabel.setBorder(BorderFactory.createTitledBorder("Scan to Pay"));

            try {
                BufferedImage qrImage = ImageIO.read(new File("qr.png")); // <-- Custom QR file
                Image scaledQR = qrImage.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                qrLabel.setIcon(new ImageIcon(scaledQR));
            } catch (IOException ex) {
                qrLabel.setText("QR Image Not Found!");
                qrLabel.setHorizontalAlignment(SwingConstants.CENTER);
            }

            qrPanel.add(qrLabel, BorderLayout.CENTER);
            frame.add(qrPanel, BorderLayout.NORTH);

            // ===== Center Panel (Logs) =====
            JTextArea outputArea = new JTextArea();
            outputArea.setEditable(false);
            outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
            outputArea.setBackground(Color.WHITE);

            JScrollPane scrollPane = new JScrollPane(outputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Transaction Logs"));
            frame.add(scrollPane, BorderLayout.CENTER);

            // ===== Amount Input Panel =====
            JPanel amountPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            amountPanel.setBackground(new Color(240, 248, 255));
            amountPanel.add(new JLabel("Enter Amount: ₹"));
            JTextField amountField = new JTextField(10);
            amountField.setFont(new Font("Arial", Font.PLAIN, 14));
            amountPanel.add(amountField);
            frame.add(amountPanel, BorderLayout.WEST);

            // ===== Bottom Panel (Buttons) =====
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            buttonPanel.setBackground(new Color(240, 248, 255));

            JButton payBtn = createStyledButton("Simulate Payment", new Color(34, 139, 34), Color.WHITE);
            JButton exitBtn = createStyledButton("Exit", new Color(128, 0, 0), Color.WHITE);

            buttonPanel.add(payBtn);
            buttonPanel.add(exitBtn);
            frame.add(buttonPanel, BorderLayout.SOUTH);

            // ===== Fake Payment Logic =====
            payBtn.addActionListener((ActionEvent e) -> {
                String amountText = amountField.getText().trim();
                if (amountText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter an amount!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    double amount = Double.parseDouble(amountText);
                    String fakeTransactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                    outputArea.append("✅ Payment Successful!\n");
                    outputArea.append("Transaction ID: " + fakeTransactionId + "\n");
                    outputArea.append("Amount Paid: ₹" + amount + " (Fake)\n");
                    outputArea.append("--------------------------------\n");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount entered!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            exitBtn.addActionListener(e -> System.exit(0));

            // ===== Frame Settings =====
            frame.setSize(500, 550);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static JButton createStyledButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(180, 40));
        return button;
    }
}
