// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 1: Encapsulation

public class WalletTest {

    // Prints a test description, the result, and what we expected.
    static void check(String description, boolean result, boolean expected) {
        String status = (result == expected) ? "PASS" : "FAIL";
        System.out.println("[" + status + "] " + description + " -> " + result);
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");
        System.out.println("Created: " + ama);
        System.out.println("Created: " + kofi);
        System.out.println();

        System.out.println("--- Deposits ---");
        check("Ama deposits GHS 8000 (valid)", ama.deposit(8000), true);
        check("Ama deposits GHS -50 (invalid)", ama.deposit(-50), false);
        check("Ama deposits GHS 0 (invalid)", ama.deposit(0), false);
        System.out.println();

        System.out.println("--- Withdrawals ---");
        check("Ama withdraws GHS 100 with wrong PIN", ama.withdraw(100, "0000"), false);
        check("Ama withdraws GHS 500 with correct PIN", ama.withdraw(500, "1234"), true);
        check("Ama withdraws GHS 0", ama.withdraw(0, "1234"), false);
        System.out.println();

        System.out.println("--- Transfers ---");
        check("Ama transfers GHS 1500 to Kofi", ama.transfer(kofi, 1500, "1234"), true);
        check("Ama transfers to null receiver", ama.transfer(null, 100, "1234"), false);
        check("Ama transfers to her own wallet", ama.transfer(ama, 100, "1234"), false);
        System.out.println("Ama: " + ama);
        System.out.println("Kofi: " + kofi);
        System.out.println();

        System.out.println("--- Balance and daily limit ---");
        check("Kofi withdraws GHS 5000 (more than his balance)", kofi.withdraw(5000, "4321"), false);
        // Ama has withdrawn 500 + 1500 = 2000 today. 2000 + 3500 = 5500 > 5000.
        check("Ama withdraws GHS 3500 (breaks daily limit)", ama.withdraw(3500, "1234"), false);
        System.out.println();

        System.out.println("--- PIN change ---");
        check("Ama changes PIN with wrong old PIN", ama.changePin("9999", "5678"), false);
        check("Ama changes PIN to 'abcd' (not 4 digits)", ama.changePin("1234", "abcd"), false);
        check("Ama changes PIN from 1234 to 5678", ama.changePin("1234", "5678"), true);
        check("Ama withdraws GHS 100 with old PIN", ama.withdraw(100, "1234"), false);
        check("Ama withdraws GHS 100 with new PIN", ama.withdraw(100, "5678"), true);
        System.out.println();

        System.out.println("--- Invalid constructor arguments ---");
        try {
            new MoMoWallet("Yaw Asante", "24123456", "1111");
            System.out.println("[FAIL] Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Caught invalid phone number: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Asante", "0551234567", "12");
            System.out.println("[FAIL] Invalid PIN was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Caught invalid PIN: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Final wallets ---");
        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}
