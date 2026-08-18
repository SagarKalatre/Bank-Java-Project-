
class BankMain {
    public static void main(String[] args) {
        Bank b = new Bank();

        b.acceptBank();
        b.showBank();
        b.withdraw(500);
        b.deposit(2000);
        b.withdraw(5000);
        b.showBank();
        System.out.println();
        System.out.println("========================================");
        System.out.println("          TRANSACTION COMPLETE");
        System.out.println("========================================");
    }
}