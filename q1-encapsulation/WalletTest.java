/*
 * Name: Kylie Christabel Eyram Dzokoto
 * Student ID: 22467527
 * Question 1: Encapsulation - test program
 */

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet ama = new MoMoWallet("Ama Yeboah", "0241264567", "1634");
        MoMoWallet kofi = new MoMoWallet("Kofi Nkrumah", "0505876543", "4321");

        System.out.println("Deposits:");
        System.out.println("deposit 1600.00 -> " + ama.deposit(1600.00));
        System.out.println("deposit 0.00 -> " + ama.deposit(0.00));
        System.out.println();

        System.out.println("Withdrawals:");
        System.out.println("withdraw 300.00 with wrong PIN 0000 -> " + ama.withdraw(300.00, "0000"));
        System.out.println("withdraw 300.00 with PIN 1634 -> " + ama.withdraw(300.00, "1634"));
        System.out.println("withdraw 50000.00 more than balance -> " + ama.withdraw(50000.00, "1634"));
        System.out.println();

        System.out.println("Daily limit:");
        System.out.println("deposit 10000.00 -> " + ama.deposit(10000.00));
        System.out.println("withdraw 4000.00 -> " + ama.withdraw(4000.00, "1634"));
        System.out.println("withdraw 1500.00 would pass the limit -> " + ama.withdraw(1500.00, "1634"));
        System.out.println();

        System.out.println("Transfers:");
        System.out.println("transfer to null wallet -> " + ama.transfer(null, 100.00, "1634"));
        System.out.println("transfer to same wallet -> " + ama.transfer(ama, 100.00, "1634"));
        System.out.println("transfer 500.00 to Kofi -> " + ama.transfer(kofi, 500.00, "1634"));
        System.out.println();

        System.out.println("PIN change:");
        System.out.println("changePin with wrong old PIN -> " + ama.changePin("9999", "4567"));
        System.out.println("changePin to 2 digits -> " + ama.changePin("1634", "12"));
        System.out.println("changePin 1234 to 4567 -> " + ama.changePin("1634", "4567"));
        System.out.println("withdraw 100.00 with old PIN 1234 -> " + ama.withdraw(100.00, "1634"));
        System.out.println("withdraw 200.00 with new PIN 4567 -> " + ama.withdraw(200.00, "4567"));
        System.out.println("withdraw 300.00 transfer already counted -> " + ama.withdraw(300.00, "4567"));
        System.out.println();

        System.out.println("Invalid constructor arguments:");
        try{
            new MoMoWallet("Yaw Sika", "241234567", "1234");
            System.out.println("no exception thrown for bad phone number");
        }
        catch(IllegalArgumentException e){
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
        try{
            new MoMoWallet("Yaw Sika", "0241112223", "12a4");
            System.out.println("no exception thrown for bad PIN");
        }
        catch(IllegalArgumentException e){
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
        System.out.println();

        System.out.println("Wallets at the end:");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}
