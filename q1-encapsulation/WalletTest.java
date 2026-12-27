/*
* Name: Samuel Osei
 * Student ID: 22467897
 * Question 1: Encapsulation (Mobile Money Wallet) - test program
 */
public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Abena Serwaa", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kojo Danquah", "0559876543", "4321");
        System.out.println("Created: " + ama);
        System.out.println("Created: " + kofi);

        System.out.println("\n--- Deposits ---");
        System.out.println("Deposit 8000 into Abena (valid): " + ama.deposit(8000));
        System.out.println("Deposit -50 into Abena (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 into Abena (invalid): " + ama.deposit(0));
        System.out.println("Abena balance: " + ama.getBalance());

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500 with correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 0 with correct PIN: " + ama.withdraw(0, "1234"));
        System.out.println("Abena balance: " + ama.getBalance());

        System.out.println("\n--- Transfer ---");
        System.out.println("Abena -> Kojo 1000 (valid): " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Abena -> Kojo 100 with wrong PIN: " + ama.transfer(kofi, 100, "9999"));
        System.out.println("Abena -> null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Abena -> Abena (same wallet): " + ama.transfer(ama, 100, "1234"));
        System.out.println("Abena: " + ama);
        System.out.println("Kojo: " + kofi);

        System.out.println("\n--- Larger than balance ---");
        System.out.println("Kojo withdraws 5000 (balance is 1000): " + kofi.withdraw(5000, "4321"));

        System.out.println("\n--- Daily limit (GHS " + MoMoWallet.DAILY_LIMIT + ") ---");
        // Abena has already withdrawn 500 + 1000 (transfer) = 1500 today, balance 6500.
        System.out.println("Withdraw 3000 (total 4500, allowed): " + ama.withdraw(3000, "1234"));
        System.out.println("Withdraw 600 (total 5100, breaks limit): " + ama.withdraw(600, "1234"));
        System.out.println("Withdraw 500 (total 5000, exactly the limit): " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 1 more (over the limit): " + ama.withdraw(1, "1234"));
        System.out.println("Abena balance: " + ama.getBalance());

        System.out.println("\n--- PIN change ---");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to 'abcd' (not digits): " + ama.changePin("1234", "abcd"));
        System.out.println("Change PIN to '12' (too short): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN 1234 -> 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Abena withdraws 10 with old PIN 1234: " + ama.withdraw(10, "1234"));
        System.out.println("Abena transfers 10 to Kojo with old PIN: " + ama.transfer(kofi, 10, "1234"));
        System.out.println("Abena transfers 10 to Kojo with new PIN: " + ama.transfer(kofi, 10, "5678")
                + " (daily limit already used, so it fails)");

        System.out.println("\n--- Invalid wallets are rejected ---");
        tryCreate("Kwesi", "12345", "1234");          // too short
        tryCreate("Kwesi", "1234567890", "1234");     // does not start with 0
        tryCreate("Kwesi", "02412345ab", "1234");     // letters
        tryCreate("Kwesi", "0241234567", "12345");    // PIN too long
        tryCreate("Kwesi", "0241234567", "12a4");     // PIN has a letter

        System.out.println("\n--- Final state ---");
        System.out.println(ama + "  | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + "  | transactions: " + kofi.getTransactionCount());
    }

    private static void tryCreate(String name, String phone, String pin) {
        try {
            new MoMoWallet(name, phone, pin);
            System.out.println("Created wallet (phone=" + phone + ", pin=" + pin + ") - unexpected!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (phone=" + phone + ", pin=" + pin + "): " + e.getMessage());
        }
    }
}
