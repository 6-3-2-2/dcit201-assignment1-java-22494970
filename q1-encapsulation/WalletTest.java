/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 1 - Encapsulation
 */

public class WalletTest {
    public static void main(String[] args){
        System.out.println("=== QUESTION 1: MOMOWALLET ENCAPSULATION TEST ===\n");

        MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Kofi Osei", "0559876543", "5678");

        System.out.println("1. Deposit Tests:");
        System.out.println("   Deposit GHS 6000 into Ama: " + w1.deposit(6000.0));
        System.out.println("   Deposit GHS -50 into Ama: " + w1.deposit(-50.0));

        System.out.println("\n2. Wrong PIN Withdrawal Test:");
        System.out.println("   Withdraw GHS 100 (Wrong PIN 0000): " + w1.withdraw(100.0, "0000")); 

        System.out.println("\n3. Successful Withdrawal Test:");
        System.out.println("   Withdraw GHS 500 (Correct PIN 1234): " + w1.withdraw(500.0, "1234"));

        System.out.println("\n4. Transfer Test:");
        System.out.println("   Transfer GHS 1000 from Ama to Kofi: " + w1.transfer(w2, 1000.0, "1234"));

        System.out.println("\n5. Insufficient Balance Test:");
        System.out.println("   Withdraw GHS 10000 from Ama: " + w1.withdraw(10000.0, "1234"));

        System.out.println("\n6. Exceed Daily Limit Test:");
        System.out.println("   Withdraw GHS 4000 (Already used 1500 today): " + w1.withdraw(4000.0, "1234"));

        System.out.println("\n7. PIN Change Test:");
        System.out.println("   Change PIN from 1234 to 4321: " + w1.changePin("1234", "4321"));
        System.out.println("   Withdraw GHS 100 using OLD PIN (1234): " + w1.withdraw(100.0, "1234")); 
        System.out.println("   Withdraw GHS 100 using NEW PIN (4321): " + w1.withdraw(100.0, "4321"));

        System.out.println("\n8. Invalid Phone Number Constructor Test:");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Bad User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("   Caught expected exception: " + e.getMessage());
        }

        System.out.println("\n9. Final Wallet States:");
        System.out.println("   Wallet 1: " + w1);
        System.out.println("   Wallet 2: " + w2);
        System.out.println("   Wallet 1 Transactions: " + w1.getTransactionCount());
        System.out.println("   Wallet 2 Transactions: " + w2.getTransactionCount());
    }
}