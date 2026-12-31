// CS25407406 - Practical Session No. 3
// BankAccount class with private fields and accessors/mutators that
// keep the balance non-negative. The invariant "balance >= 0" cannot
// be broken from outside the class.

public class BankAccount {
    private String owner;      // private: not reachable from outside
    private double balance;

    public BankAccount(String owner, double openingBalance) {
        this.owner = owner;
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.balance = openingBalance;
    }

    // ---- Accessor (read-only access) ----
    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    // ---- Mutators: every write is validated, so the invariant holds ----
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds: balance is " + balance);
        }
        balance -= amount;   // balance can never go below 0
    }
}
