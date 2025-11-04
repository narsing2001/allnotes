import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// Custom Exceptions
class AmountNotCreditedException extends Exception {
    public AmountNotCreditedException(String message) { super(message); }
}
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) { super(message); }
}
class CheckBalanceException extends Exception {
    public CheckBalanceException(String message) { super(message); }
}

// Bank Account Logic
class BankAccount {
    private int balance = 500;

    public synchronized void deposit(int amount) throws AmountNotCreditedException {
        if (amount <= 0) throw new AmountNotCreditedException("Deposit must be > 0.");
        balance += amount;
    }

    public synchronized void withdraw(int amount) throws InsufficientBalanceException {
        if (balance >= amount) balance -= amount;
        else throw new InsufficientBalanceException("Insufficient balance! Available: " + balance);
    }

    public synchronized int getBalance() throws CheckBalanceException {
        if (balance < 0) throw new CheckBalanceException("Invalid account state.");
        return balance;
    }
}

// Main UI Class
public class BankUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankUI::new);
    }

    private final BankAccount account = new BankAccount();
    private final JTextField amountField = new JTextField(10);
    private final JLabel balanceLabel = new JLabel("₹ 500");
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Type", "Amount", "Balance"}, 0);

    public BankUI() {
        JFrame frame = new JFrame("💳 Bank Transaction System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(Color.decode("#f4f6f9"));

        // Dashboard Panel
        JPanel dashboard = new JPanel();
        dashboard.setBackground(new Color(33, 150, 243));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 28));
        balanceLabel.setForeground(Color.WHITE);
        dashboard.add(new JLabel("<html><font color='white' size='5'>Balance: </font></html>"));
        dashboard.add(balanceLabel);

        // Amount Input
        JPanel amountPanel = new JPanel();
        amountPanel.setBackground(Color.decode("#f4f6f9"));
        amountPanel.add(new JLabel("Enter Amount:"));
        amountPanel.add(amountField);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        buttonPanel.setBackground(Color.decode("#f4f6f9"));

        JButton depositBtn = createStyledButton("Deposit", new Color(76, 175, 80));
        JButton withdrawBtn = createStyledButton("Withdraw", new Color(244, 67, 54));
        JButton balanceBtn = createStyledButton("Check Balance", new Color(255, 152, 0));
        JButton clearBtn = createStyledButton("Clear Logs", new Color(96, 125, 139));
        JButton exitBtn = createStyledButton("Exit", new Color(121, 85, 72));

        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(balanceBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);

        // Transaction Table
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Transaction History"));

        // Actions
        depositBtn.addActionListener(e -> handleDeposit());
        withdrawBtn.addActionListener(e -> handleWithdraw());
        balanceBtn.addActionListener(e -> handleCheckBalance());
        clearBtn.addActionListener(e -> tableModel.setRowCount(0));
        exitBtn.addActionListener(e -> System.exit(0));

        // Layout
        frame.add(dashboard, BorderLayout.NORTH);
        frame.add(amountPanel, BorderLayout.WEST);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(scrollPane, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });
        return btn;
    }

    private void handleDeposit() {
        int amount = getAmountInput();
        if (amount == -1) return;

        try {
            account.deposit(amount);
            int bal = account.getBalance();
            balanceLabel.setText("₹ " + bal);
            tableModel.addRow(new Object[]{"Deposit", amount, bal});
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleWithdraw() {
        int amount = getAmountInput();
        if (amount == -1) return;

        try {
            account.withdraw(amount);
            int bal = account.getBalance();
            balanceLabel.setText("₹ " + bal);
            tableModel.addRow(new Object[]{"Withdraw", amount, bal});
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleCheckBalance() {
        try {
            int bal = account.getBalance();
            JOptionPane.showMessageDialog(null, "Current Balance: ₹ " + bal, "Balance", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private int getAmountInput() {
        try {
            return Integer.parseInt(amountField.getText().trim());
        } catch (NumberFormatException e) {
            showError("Please enter a valid number.");
            return -1;
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
