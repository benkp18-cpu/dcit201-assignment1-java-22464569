// Name: Ben Kpodo
// Student ID: 22464569
// Question 4: Abstraction

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Mensah", "0209876543", "5678");

        System.out.println("Valid deposit: " + wallet1.deposit(3000.00));

        System.out.println("Invalid deposit: " + wallet1.deposit(0));

        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "1111"));

        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("Withdrawal larger than balance: " + wallet1.withdraw(2000, "1234"));
System.out.println("Transfer to null receiver: " + wallet1.transfer(null, 100.0, "1234"));

System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100.0, "1234"));
        wallet1.deposit(5000);

        System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(4000, "1234"));

        System.out.println("PIN changed: " + wallet1.changePin("1234", "4321"));

        System.out.println("Withdrawal using new PIN: " + wallet1.withdraw(100, "4321"));

        try {
            MoMoWallet invalidWallet = new MoMoWallet("John Mensah", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Ama's transactions: " + wallet1.getTransactionCount());
        System.out.println("Kofi's transactions: " + wallet2.getTransactionCount());
    }
}
