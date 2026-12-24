/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 1: Encapsulation - WalletTest
 */
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Adjei", "0597893245", "5678");
        System.out.println("1. Valid deposit (6000): " + ama.deposit(6000));
        System.out.println("2. Invalid deposit (-50): " + ama.deposit(-50));
        System.out.println("3. Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("4. Withdraw with correct PIN: " + ama.withdraw(3000, "1234"));
    }
}
