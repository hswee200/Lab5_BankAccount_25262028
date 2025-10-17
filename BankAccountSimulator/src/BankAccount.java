public class BankAccount {
    private static final double CURRENT_ACC_MIN_BALANCE = 30;
    private static final double SAVINGS_ACC_MIN_BALANCE = 60;
    private static final double SAVINGS_INTEREST_RATE = 0.2;
    private static final double CURRENT_INTEREST_RATE = 0.1;
    private static final int CURRENT_MAINTENANCE_FEE = 30;
    private static final short WITHDRAWAL_LIMIT = 2;
    private static final short CURRENT_ACC_WITHDRAWAL_LIMIT = -1;


    private AccountType accountType;
    private String accountId;
    private double balance;
    private int numberOfWithdrawals;
    private boolean inTheRed;
    private double minBalance;
    private double currentAccountMinimumBalance;
    private double savingsAccountMinimumBalance;
    private double interestRate;
    private int maintenanceFee;


    public BankAccount(AccountType Type, String Id) {
        balance = 0;
        numberOfWithdrawals = 0;
        accountType = Type;
        accountId = Id;

        if (Type == AccountType.CURRENT) {
            minBalance = CURRENT_ACC_MIN_BALANCE;
            interestRate = 0;
            maintenanceFee = CURRENT_MAINTENANCE_FEE;
        } else if (Type == AccountType.SAVING) {
            minBalance = SAVINGS_ACC_MIN_BALANCE;
            interestRate = SAVINGS_INTEREST_RATE;
            maintenanceFee = 0;

        }
        inTheRed = balance < minBalance;
    }

    public BankAccount(AccountType Type, String Id, double openingBalance) {
        balance = openingBalance;
        numberOfWithdrawals = 0;
        accountType = Type;
        accountId = Id;

        if (Type == AccountType.CURRENT) {
            minBalance = CURRENT_ACC_MIN_BALANCE;
            interestRate = 0;
            maintenanceFee = CURRENT_MAINTENANCE_FEE;

        } else if (Type == AccountType.SAVING) {
            minBalance = SAVINGS_ACC_MIN_BALANCE;
            interestRate = SAVINGS_INTEREST_RATE;
            maintenanceFee = 0;

        }

        inTheRed = balance < minBalance;

    }

    public double getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getMinBalance() {
        return minBalance;
    }

    public boolean withdraw(double amount) {
        if (inTheRed) {
            System.out.println("Sorry cannot perform withdrawal: Insufficient balance");
            return false;
        }
        if (numberOfWithdrawals != -1 && numberOfWithdrawals >= WITHDRAWAL_LIMIT) {
            System.out.println("Sorry cannot perform withdrawal: Withdrawal limit reached");
            return false;
        }
        if ((balance - amount) < minBalance) {
            System.out.println("Sorry cannot perform withdrawal: Insufficient balance");
            return false;
        }
        balance -= amount;
        numberOfWithdrawals++;
        inTheRed = balance < minBalance;
        return true;
        }
        public void deposit(double amount){
        balance= amount + balance;
        }
        public void performMonthlyMaintenance(){
            double earnedInterest = balance * (interestRate / 12);

            balance += earnedInterest;
            balance -= maintenanceFee;
            inTheRed = balance < minBalance;

            numberOfWithdrawals = 0;

            System.out.println("Earned interest: " + earnedInterest);
            System.out.println("Maintenance fee: " + maintenanceFee);
            System.out.println("Updated balance: " + balance);

            if (inTheRed) {
                System.out.println("WARNING: This account is in the red!");
            }

        }
    public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
        boolean success;

        if (transferTo) {
            // Withdraw from this account
            success = this.withdraw(amount);
            if (success) {
                otherAccount.deposit(amount);
                return true;
            } else {
                System.out.println("Transfer failed: Unable to withdraw from source account.");
                return false;
            }
        } else {
            // Withdraw from the other account
            success = otherAccount.withdraw(amount);
            if (success) {
                this.deposit(amount);
                return true;
            } else {
                System.out.println("Transfer failed: Unable to withdraw from other account.");
                return false;
            }
        }
    }

}



