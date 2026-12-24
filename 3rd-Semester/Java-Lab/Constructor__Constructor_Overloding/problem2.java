/*
 * 2.	Create a Java program with a class named BankAccount. The class should contain fields for the account holder's name, address, account number, and balance. Include a method to display account details, a method to deposit amount, and a method to withdraw amount.
 */



class BankAccount{
    String name,address, accountNumber;
    int balance;
    BankAccount(String name, String address, String accountNumber, int balance){
        this.name = name;
        this.address=address;
        this.accountNumber=accountNumber;
        this.balance = balance;
    }
    void deposit(int taka){
        balance = balance+taka;
    }
    void withdraw(int taka){
        if(taka>balance){
            System.out.println("invalid amount");
            return;
        }
        balance = balance-taka;
    }
    void show(){
        System.out.println("Balance:"+balance);
        
    }
}

public class problem2 {
    public static void main(String[] args) {
        // Scanner obj = new Scanner()
        BankAccount obj1 = new BankAccount("Asif","rajshahi","242311099", 25000);
        obj1.show();
        obj1.deposit(2000);
        System.out.println("after deposit");
        obj1.show();
        System.out.println("After withdraw");
        obj1.withdraw(50000);
        obj1.show();

    }
}
