package Mastery;
import java.text.NumberFormat;

public class account {
    private double balance;
    private customer cust;
    private String acctID;

    /**
     * constructor
     * pre: none
     * post: An account has been created. Balance and 
     * customer data has been initialized with parameters.
     */
    public account(double bal, String fName, String lName, String street, String city, String province, String postalCode) {
        balance = bal;
        cust = new customer(fName, lName, street, city, province, postalCode);
        acctID = fName.substring(0, 1) + lName;
    }

    /**
     * constructor
     * pre: none
     * post: An empty account has been created with the specified account ID.
     */
    public account(String ID) {
        balance = 0;
        cust = new customer("", "", "", "", "", "");
        acctID = ID;
    }

    /** 
     * Returns the account ID.
     */
    public String getID() {
        return acctID;
    }

    /** 
     * Returns the current balance.
     */
    public double getBalance() {
        return balance;
    }

    /** 
     * A deposit is made to the account.
     */
    public void deposit(double amt) {
        balance += amt;
    }

    /** 
     * A withdrawal is made from the account if there is enough money.
     */
    public void withdrawal(double amt) {
        if (amt <= balance) {
            balance -= amt;
        } else {
            System.out.println("Not enough money in account.");
        }
    }

    /**
     * Updates the customer's address information.
     */
    public void changeAddress(String street, String city, String province, String postalCode) {
        cust.changestreet(street);
        cust.changecity(city);
        cust.changeprovince(province);
        cust.changepostalcode(postalCode);
    }

    /** 
     * Returns a true when objects have matching account ids.
     */
    public boolean equals(Object acct) {
        account testAcct = (account) acct;
        return acctID.equals(testAcct.acctID);
    }

    /** 
     * Returns a String that represents the Account object.
     */
    public String toString() {
        String accountString;
        NumberFormat money = NumberFormat.getCurrencyInstance();

        accountString = acctID + "\n";
        accountString += cust.toString();
        accountString += "Current balance is " + money.format(balance);
        return accountString;
    }
}
