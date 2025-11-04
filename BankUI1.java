import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.UUID;

// Custom Exceptions
class AmountNotCreditedException extends Exception {
    public AmountNotCreditedException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class CheckBalanceException extends Exception {
    public CheckBalanceException(String message) {
        super(message);
    }
}

// Bank Account Logic
class BankAccount1 {
    private int balance = 500;

    public synchronized void deposit(int amount) throws AmountNotCreditedException {
        if (amount <= 0) {
            throw new AmountNotCreditedException("Deposit amount must be greater than zero.");
        }
        balance += amount;
    }

    public synchronized void withdraw(int amount) throws InsufficientBalanceException {
        if (balance >= amount) {
            balance -= amount;
        } else {
            throw new InsufficientBalanceException("Insufficient balance! Available: " + balance);
        }
    }

    public synchronized int getBalance() throws CheckBalanceException {
        if (balance < 0) {
            throw new CheckBalanceException("Account in invalid state.");
        }
        return balance;
    }
}

// Main UI Class
public class BankUI1 {
    private static ImageIcon staticQRIcon; // static QR loaded once

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            loadStaticQR();
            new BankUI1();
        });
    }

    private final BankAccount1 account = new BankAccount1();
    private final JTextArea outputArea = new JTextArea(10, 35);
    private final JTextField amountField = new JTextField(10);

    public BankUI1() {
        JFrame frame = new JFrame("💳 Bank Transaction System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(240, 248, 255));

        // ===== Top Panel =====
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Bank Transaction System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel amountPanel = new JPanel();
        amountPanel.setBackground(new Color(240, 248, 255));
        amountPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        amountPanel.add(amountLabel);

        amountField.setPreferredSize(new Dimension(300, 30));
        amountField.setFont(new Font("Arial", Font.PLAIN, 14));
        amountPanel.add(amountField);

        topPanel.add(amountPanel, BorderLayout.SOUTH);
        frame.add(topPanel, BorderLayout.NORTH);

        // ===== Buttons Panel =====
        JButton depositBtn = createStyledButton("Deposit", new Color(34, 139, 34), Color.WHITE);
        JButton withdrawBtn = createStyledButton("Withdraw", new Color(220, 20, 60), Color.WHITE);
        JButton balanceBtn = createStyledButton("Check Balance", new Color(255, 165, 0), Color.BLACK);
        JButton exitBtn = createStyledButton("Exit", new Color(128, 0, 0), Color.WHITE);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(balanceBtn);
        buttonPanel.add(exitBtn);

        frame.add(buttonPanel, BorderLayout.CENTER);

        // ===== Output Area =====
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Transaction Logs"));
        frame.add(scrollPane, BorderLayout.SOUTH);

        // ===== Actions =====
        depositBtn.addActionListener(e -> openPaymentWindow());
        withdrawBtn.addActionListener(e -> handleWithdraw());
        balanceBtn.addActionListener(e -> handleCheckBalance());
        exitBtn.addActionListener(e -> System.exit(0));

        // ===== Frame Settings =====
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Loads the static QR once at app start
    private static void loadStaticQR() {
        staticQRIcon = new ImageIcon("qr.png"); // must exist in your project folder
        if (staticQRIcon.getIconWidth() <= 0) {
            JOptionPane.showMessageDialog(null, "QR image not found! Please place 'qr.png' in the project folder.");
        }
    }

    private JButton createStyledButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(150, 35));
        return button;
    }

    // Payment window always uses static QR
    private void openPaymentWindow() {
        int amount = getAmountInput();
        if (amount == -1) return;

        JFrame payFrame = new JFrame("Simulate Payment");
        payFrame.setLayout(new BorderLayout(10, 10));
        payFrame.getContentPane().setBackground(new Color(240, 248, 255));

        JLabel qrLabel = new JLabel(staticQRIcon);
        qrLabel.setHorizontalAlignment(JLabel.CENTER);
        qrLabel.setBorder(BorderFactory.createTitledBorder("Scan to Pay"));
        payFrame.add(qrLabel, BorderLayout.CENTER);

        JButton simulateBtn = createStyledButton("Simulate Payment", new Color(34, 139, 34), Color.WHITE);
        simulateBtn.addActionListener((ActionEvent e) -> simulatePayment(amount, payFrame));

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(240, 248, 255));
        btnPanel.add(simulateBtn);
        payFrame.add(btnPanel, BorderLayout.SOUTH);

        payFrame.setSize(350, 400);
        payFrame.setLocationRelativeTo(null);
        payFrame.setVisible(true);
    }

    private void simulatePayment(int amount, JFrame payFrame) {
        String fakeTransactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        appendOutput("✅ Payment Successful! Amount: " + amount);
        appendOutput("Transaction ID: " + fakeTransactionId);

        try {
            account.deposit(amount);
            appendOutput("💰 New Balance: " + account.getBalance());
        } catch (AmountNotCreditedException | CheckBalanceException ex) {
            appendOutput("❌ " + ex.getMessage());
        }
        payFrame.dispose();
    }

    private void handleWithdraw() {
        int amount = getAmountInput();
        if (amount == -1) return;

        Thread t = new Thread(() -> {
            try {
                account.withdraw(amount);
                appendOutput("💸 Withdrawn: " + amount + " | Current Balance: " + account.getBalance());
            } catch (InsufficientBalanceException | CheckBalanceException ex) {
                appendOutput("❌ " + ex.getMessage());
            }
        });
        t.start();
    }

    private void handleCheckBalance() {
        Thread t = new Thread(() -> {
            try {
                appendOutput("📌 Current Balance: " + account.getBalance());
            } catch (CheckBalanceException ex) {
                appendOutput("❌ " + ex.getMessage());
            }
        });
        t.start();
    }

    private int getAmountInput() {
        try {
            return Integer.parseInt(amountField.getText().trim());
        } catch (NumberFormatException e) {
            appendOutput("⚠ Please enter a valid number.");
            return -1;
        }
    }

    private void appendOutput(String message) {
        SwingUtilities.invokeLater(() -> outputArea.append(message + "\n"));
    }
}
