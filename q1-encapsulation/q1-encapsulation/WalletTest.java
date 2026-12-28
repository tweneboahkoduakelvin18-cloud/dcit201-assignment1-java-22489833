

// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:1 ENCAPSULATION


public class WalletTest {
    
    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("John Mensah", "0551234567", "5678");


        System.out.println("Valid Deposit:");
        System.out.println(wallet1.deposit(7000));

        System.out.println("\nInvalid Deposit:");
        System.out.println(wallet1.deposit(-500));

        System.out.println("\nWithdrawal with Wrong PIN:");
        System.out.println(wallet1.withdraw(200, "0000"));
        
 

        System.out.println("\nSuccessful Withdrawal:");
        System.out.println(wallet1.withdraw(500, "1234"));

        System.out.println("\nTransfer Between Wallets:");
        System.out.println(wallet1.transfer(wallet2, 300, "1234"));

        System.out.println("\nWithdrawal Larger Than Balance:");
        System.out.println(wallet2.withdraw(1500, "5678"));
        System.out.println("\nWithdrawal Above Daily Limit:");
        System.out.println(wallet1.withdraw(4500, "1234"));

        System.out.println("\nPIN Change:");
        System.out.println(wallet1.changePin("1234", "4321"));

        System.out.println("\nInvalid Phone Number:");

        try {
            MoMoWallet wallet3 =
                    new MoMoWallet("Peter Mensah", "123456789", "1234");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\nFINAL WALLET DETAILS");

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}

