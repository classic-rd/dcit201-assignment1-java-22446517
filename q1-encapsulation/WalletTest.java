// Name: DJANGMATEY RAPHAEL KOFI | Student ID: 22446517 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 10000: " + ama.deposit(10000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws more than balance: " + kofi.withdraw(2000, "5678"));
        System.out.println("Ama breaks daily limit (4000 more): " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN to 12: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN to 4321: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241111111", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}