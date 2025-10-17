public class TestBankAccount {
    public static void main(String[] args) {
        BankAccount savings = new BankAccount(AccountType.SAVING, "S001", 500);
        BankAccount current = new BankAccount(AccountType.CURRENT, "C001", 100);

        // Transfer from savings → current
        System.out.println("\nTransferring 50 from savings to current...");
        boolean result1 = savings.transfer(true, current, 50);

        // Transfer from current → savings
        System.out.println("\nTransferring 20 from current to savings...");
        boolean result2 = savings.transfer(false, current, 20);

        System.out.println("\nSavings balance: " + savings.getBalance());
        System.out.println("Current balance: " + current.getBalance());
    }
}
