import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Bank {

    private long accountNumber;
    private String accountHolder;
    private double balance;
    private int pin;

    // Non-parameterized constructor
    public Bank() {
    }

    // Parameterized constructor
    public Bank(long accountNumber, String accountHolder, double balance, int pin) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    // Getters and Setters
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }
    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    public String getAccountHolder() {
        return accountHolder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
    public int getPin() {
        return pin;
    }

    // Accept details
    public void acceptBank() {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        System.out.println("========================================");
        System.out.println("           CREATE BANK ACCOUNT");
        System.out.println("========================================");

        System.out.print("Account Number : ");
        setAccountNumber(sc.nextLong());

        sc.nextLine();

        System.out.print("Account Holder : ");
        setAccountHolder(sc.nextLine());

        System.out.print("Initial Balance: ");
        setBalance(sc.nextDouble());

        System.out.print("PIN            : ");
        setPin(sc.nextInt());

        System.out.println();
        System.out.println("Account created successfully!");
    }

    // Show details
    public void showBank() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("           ACCOUNT DETAILS");
        System.out.println("========================================");

        System.out.printf("%-16s : %d%n",
                "Account Number", getAccountNumber());

        System.out.printf("%-16s : %s%n",
                "Account Holder", getAccountHolder());

        System.out.printf("%-16s : ₹%.2f%n",
                "Balance", getBalance());

        System.out.printf("%-16s : %d%n",
                "PIN", getPin());

        System.out.println("========================================");
    }

    // Withdraw
    public void withdraw(double amount) {

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("              WITHDRAW");
        System.out.println("----------------------------------------");

        try {
            if (amount > getBalance()) {
                throw new InsufficientBalanceException(
                        "Insufficient Balance!"
                );
            }

            setBalance(getBalance() - amount);

            System.out.printf("Amount Withdrawn : ₹%.2f%n", amount);
            System.out.printf("New Balance      : ₹%.2f%n",getBalance());

        } catch (InsufficientBalanceException e) {

            System.out.println("ERROR : " + e.getMessage());
        }
    }

    // Deposit
    public void deposit(double amount) {

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("               DEPOSIT");
        System.out.println("----------------------------------------");

        try {
            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Deposit amount must be greater than 0."
                );
            }

            setBalance(getBalance() + amount);

            System.out.printf("Amount Deposited : ₹%.2f%n", amount);
            System.out.printf("New Balance      : ₹%.2f%n",getBalance());

        } catch (IllegalArgumentException e) {

            System.out.println("ERROR : " + e.getMessage());
        }
    }
}