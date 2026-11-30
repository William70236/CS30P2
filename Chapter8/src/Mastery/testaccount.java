package Mastery;

public class testaccount {
    public static void main(String[] args) {
        personalaccount myAcct = new personalaccount(
            150.00, 
            "Jane", 
            "Doe", 
            "123 Maple St", 
            "Calgary", 
            "AB", 
            "T2K 1A1"
        );

        System.out.println("--- Initial Account Details ---");
        System.out.println(myAcct);
        myAcct.deposit(50.00);
        System.out.println("\n--- After $50.00 Deposit ---");
        System.out.println("Balance: $" + myAcct.getBalance());

        myAcct.withdrawal(120.00);
        System.out.println("\n--- After $120.00 Withdrawal (Includes $2.00 Low Balance Fee) ---");
        System.out.println("Balance: $" + myAcct.getBalance());

        myAcct.changeAddress("456 Oak Ave", "Edmonton", "AB", "T5J 2R7");
        System.out.println("\n--- After Address Change ---");
        System.out.println(myAcct);
    }
}
