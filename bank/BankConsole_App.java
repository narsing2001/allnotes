import java.util.Scanner;

// amount not credited exception
class AmountNotCreditedException1 extends Exception {
    public AmountNotCreditedException1(String message) {
        super(message);
    }
}

// Custom Exception for insufficient balance
class InsufficientBalanceException1 extends Exception {
    public InsufficientBalanceException1(String message) {
        super(message);
    }
}

// Custom Exception for balance check
class CheckBalanceException1 extends Exception {
    public CheckBalanceException1(String message) {
        super(message);
    }
}

class Bankaccount {

    private int balance = 500;

    public synchronized void Deposite(int amount) throws AmountNotCreditedException1 {
        if (amount <= 0) {
            throw new AmountNotCreditedException1("Deposit amount must be greater than zero.");
        }

        boolean transactionSuccess = true; // In real life, check DB/API
        if (!transactionSuccess) {
            throw new AmountNotCreditedException1("Transaction failed. Amount could not be credited.");
        }
        balance += amount;
        System.out.println("\nAmount Deposited Successfully: " + amount + " rs");
        System.out.println("Your current balance is: " + balance + " rs");
        System.out.println("-----------------------------------------------------");
        System.out.print("Enter the choice to continue: ");
    }

    public synchronized void Withdraw(int amount) throws InsufficientBalanceException1 {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("\nWithdraw amount: " + amount);
            System.out.println("Current balance: " + balance);
        } else {
            throw new InsufficientBalanceException1(
                    "Insufficient balance! Tried to withdraw: " + amount + ", Available: " + balance
            );
        }
        System.out.println("-----------------------------------------------------");
        System.out.print("Enter the choice to continue: ");
    }

    public synchronized int getBalance() throws CheckBalanceException1 {
        if (balance < 0) {
            throw new CheckBalanceException1("Error retrieving balance! Account in invalid state.");
        }
        return balance;
    }
}

public class BankConsole_App {
    public static void main(String[] args) {
        Bankaccount account = new Bankaccount();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nChoose Operation:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Get Balance");
            System.out.println("4. Exit");
            System.out.println("--------------------------------");
            System.out.print("Choose Menu choice for Deposit/Withdraw/Check Balance: ");
            choice = sc.nextInt();
            System.out.println("------------------------------------------------");

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ");
                    int amount = sc.nextInt();
                    Thread depositThread = new Thread(() -> {
                        try {
                            account.Deposite(amount);
                        } catch (AmountNotCreditedException1 e) {
                            System.out.println();
                            System.err.println(Thread.currentThread().getName() + " → Transaction failed!: " + e.getMessage());
                            System.out.println();
                            System.out.print("Enter the choice to continue: ");
                        }
                    }, "DepositThread");
                    depositThread.start();
                }

                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    int amount = sc.nextInt();
                    Thread withdrawThread = new Thread(() -> {
                        try {
                            account.Withdraw(amount);
                        } catch (InsufficientBalanceException1 e) {
                          //  System.out.println();
                            System.err.println(Thread.currentThread().getName() + " → Transaction failed: " + e.getMessage());
                            System.out.println();
                            System.out.print("Enter the choice to continue:\n");
                        }
                    }, "WithdrawThread");
                    withdrawThread.start();
                }

                case 3 -> {
                    Thread getBalanceThread = new Thread(() -> {
                        try {
                            int bal = account.getBalance();
                            System.out.println("\nCurrent Balance: " + bal);
                        } catch (CheckBalanceException1 e) {
                            //System.out.println();
                            System.out.println(Thread.currentThread().getName() + " → Balance check failed: " + e.getMessage());
                            System.out.print("Enter the choice to continue: ");
                        }
                        System.out.println();
                    }, "CheckBalanceThread");
                    getBalanceThread.start();
                }

                case 4 -> {
                    System.out.println("Exiting... Thank you! Visit Again!");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
