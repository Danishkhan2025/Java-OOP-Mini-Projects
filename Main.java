// class BankAccount{
//    int accountNumber;
//    double balance;


//    // public void withdraw(){
//    //    accountNumber-=balance;

   
//    public void displayBalance(){
//       System.out.println("Account No"+ accountNumber);
//       System.out.println("Balance is: "+ balance);
//    }
// }
//    class problem5{
//       public static void main(String[] args) {
//          BankAccount a1=new BankAccount();
//          a1.accountNumber=002;
//          a1.balance=900;
//          // a1.deposit();
//          a1.displayBalance();
         
//       }
//    }
   // Define BankAccount class
class BankAccount {
    int accountNumber;
    double balance;

    // Method to show account details
    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create first object
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 101;
        acc1.balance = 5000;

        // Create second object
        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 102;
        acc2.balance = 10000;

        // Display both accounts
        acc1.displayAccount();
        acc2.displayAccount();
    }
}


