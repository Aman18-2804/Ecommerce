/**
 * Abstraction understanding => we use private keyword to hide the balance and name.
 * Encapsulation =>wrapping up the data member and member function into a single unit.
 * then we create the Test class to find out how abstraction work.
 */

public class ATM {

   private  String accountHolderName;

    private double balance;

    ATM (String name,double bal)
    {
        this.accountHolderName = name;
        this.balance = bal;
    }

    public static void main(String[] args) {
           ATM atm = new ATM("Rohan",10000);
           atm.showBal();
    }

    void showBal()
    {
        System.out.println("Your current balance is "+balance);
    }
}
