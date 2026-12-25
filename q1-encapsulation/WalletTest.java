// Name: Ayizanga Maureen Anuwe
// Student ID: 22466726
// Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Over balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Zero withdrawal: " + ama.withdraw(0, "4321"));
System.out.println("Transfer to null: " + ama.transfer(null, 10, "4321"));
System.out.println("Transfer to self: " + ama.transfer(ama, 10, "4321"));
System.out.println("Wrong old PIN: " + ama.changePin("0000", "1111"));
System.out.println("Short new PIN: " + ama.changePin("4321", "12"));
try {
    new MoMoWallet("Bad PIN", "0241234567", "12");
} catch (IllegalArgumentException e) {
    System.out.println("Caught: " + e.getMessage());
}
System.out.println("Ama transactions: " + ama.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}
