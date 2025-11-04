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
class BankAccount {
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
public class BankUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankUI::new);
    }

    private final BankAccount account = new BankAccount();
    private final JTextArea outputArea = new JTextArea(10, 35);
    private final JTextField amountField = new JTextField(10);

    public BankUI() {
        JFrame frame = new JFrame("💳 Bank Transaction System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(240, 248, 255));

        // Top Panel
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

        // Buttons
        JButton depositBtn = createStyledButton("Deposit", new Color(71, 191, 13), Color.WHITE);
        JButton withdrawBtn = createStyledButton("Withdraw", new Color(221, 212, 47), Color.WHITE);
        JButton balanceBtn = createStyledButton("Check Balance", new Color(42, 236, 229), Color.BLACK);
        JButton fakePaymentBtn = createStyledButton("QR Payment", new Color(70, 130, 180), Color.WHITE);
        JButton exitBtn = createStyledButton("Exit", new Color(234, 45, 79), Color.WHITE);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(new Color(187, 216, 207, 190));
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(balanceBtn);
        buttonPanel.add(fakePaymentBtn);
        buttonPanel.add(exitBtn);

        // Output area
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Transaction Logs"));

        // Add components
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(scrollPane, BorderLayout.SOUTH);

        // Actions
        depositBtn.addActionListener(e -> handleDeposit());
        withdrawBtn.addActionListener(e -> handleWithdraw());
        balanceBtn.addActionListener(e -> handleCheckBalance());
        exitBtn.addActionListener(e -> System.exit(0));

        fakePaymentBtn.addActionListener(e -> showFakePaymentPopup());

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        return button;
    }

    private void handleDeposit() {
        int amount = getAmountInput();
        if (amount == -1) return;

        Thread t = new Thread(() -> {
            try {
                account.deposit(amount);
                appendOutput("✅ Deposited: " + amount + " | Current Balance: " + account.getBalance());
            } catch (AmountNotCreditedException | CheckBalanceException ex) {
                appendOutput("❌ " + ex.getMessage());
            }
        });
        t.start();
    }

    private void handleWithdraw() {
        int amount = getAmountInput();
        if (amount == -1) return;

        Thread t = new Thread(() -> {
            try {
                account.withdraw(amount);
                appendOutput("💰 Withdrawn: " + amount + " | Current Balance: " + account.getBalance());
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



    private void showFakePaymentPopup() {
        int amount = getAmountInput();
        if (amount == -1) return; // If invalid, stop

        String transactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        JLabel qrLabel = new JLabel(new ImageIcon("qr.jpeg"));
        qrLabel.setHorizontalAlignment(JLabel.CENTER);

        JOptionPane.showMessageDialog(null, qrLabel, "Scan to Pay ₹" + amount, JOptionPane.PLAIN_MESSAGE);

        appendOutput("✅ Fake Payment Completed");
        appendOutput("Transaction ID: " + transactionId);
        appendOutput("Amount Paid: ₹" + amount + " (Fake)");
        appendOutput("--------------------------------");
    }



}
