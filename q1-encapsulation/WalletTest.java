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
        System.out.println("5. Transfer 500 to Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("6. More than balance: " + ama.withdraw(9000, "1234"));
        System.out.println("7. Over daily limit: " + ama.withdraw(1600, "1234"));
        System.out.println("8a. Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("8b. Withdraw with new Pin: " + ama.withdraw(100, "4321"));

        try

        {
            MoMoWallet Kojo = new MoMoWallet("Kojo Frimpong", "12345", "1357");
        } catch (IllegalArgumentException e) {
            System.out.println("9. Invalid phone caught: " + e.getMessage());
        }
        System.out.println(ama);
        System.out.println(kofi);
    }
}