/*2.	Write a Java program with an abstract class BankAccount containing variables accountNumber, accountHolderName, and balance, along with abstract methods deposit() and withdraw(). Create a subclass SavingsAccount that implements these abstract methods. Demonstrate the functionality by performing deposits and withdrawals, then displaying the updated balance. */

abstract class BankAccount{
    int accountNumber, balance;
    String accountHolderName;
    abstract void deposit(int money);
    abstract void withdraw(int money);
    void hello(){
        System.out.println("hiii subbraa");
    }
} 

class SavingsAccount extends BankAccount{
    SavingsAccount(String accountHolderName, int accountNumber, int balance){
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    @Override
    void deposit(int money){
        balance += money;
        System.out.println("money after deposit: "+ balance);
    }
    @Override
    void withdraw(int money){
        if(money>balance){
            System.out.println("insufficent balance");
        }
        else{
            balance -= money;
            System.out.println("money after withdraw: "+ balance);

        }
    }
    void show(){
        System.out.println("account name: "+accountHolderName);
        System.out.println("account number: "+accountNumber);
        System.out.println("Current balance: "+balance);
    }
}

public class problem2 {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount("Subbra",92,13000);
        account.deposit(2500);
        account.withdraw(15000);
        account.show();
        account.hello();
    }
}
