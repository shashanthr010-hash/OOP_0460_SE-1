// CS25407406 - Practical Session No. 3
// Test cases showing that the non-negative balance invariant cannot
// be broken from outside the class: every illegal attempt throws.

public class TestBankAccount {
    static int passed = 0;

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Shashanth", 500.0);
        System.out.println("Initial balance: " + acc.getBalance());

        // 1. Valid operations keep the invariant
        acc.deposit(200);
        check(acc.getBalance() == 700.0, "deposit(200) -> balance 700");
        acc.withdraw(300);
        check(acc.getBalance() == 400.0, "withdraw(300) -> balance 400");

        // 2. Direct field access is impossible (compile error)
        System.out.println("\n[Compile-time check]");
        System.out.println("acc.balance = -1;   // -> error: balance has private access in BankAccount");
        System.out.println("acc.owner = \"X\";    // -> error: owner has private access in BankAccount");
        System.out.println("(These lines are commented out: the compiler itself rejects them.)");
        // acc.balance = -1;   // <-- UNCOMMENTING THIS FAILS TO COMPILE

        // 3. Illegal attempts must throw and leave balance unchanged
        expectRejected("withdraw more than balance", () -> acc.withdraw(100000));
        check(acc.getBalance() == 400.0, "balance unchanged after rejected withdrawal");

        expectRejected("negative deposit", () -> acc.deposit(-50));
        check(acc.getBalance() == 400.0, "balance unchanged after rejected deposit");

        expectRejected("zero withdrawal", () -> acc.withdraw(0));

        expectRejected("negative opening balance", () -> new BankAccount("Test", -100));

        System.out.println("\n" + passed + " checks passed - invariant cannot be broken from outside.");
    }

    static void expectRejected(String what, Runnable action) {
        try {
            action.run();
            System.out.println("[FAIL] " + what + " was allowed (should have thrown)!");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] " + what + " -> rejected: " + e.getMessage());
            passed++;
        }
    }

    static void check(boolean ok, String what) {
        if (ok) { System.out.println("[PASS] " + what); passed++; }
        else System.out.println("[FAIL] " + what);
    }
}
