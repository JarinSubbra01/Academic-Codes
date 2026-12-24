/*1.	Create an Account class with two private data members: Account_No and Balance. The class should also include a static data member C to track the total number of accounts created. In the main method, create three account objects, calculate and display the average balance of these accounts */

class Account {
    private int Account_No;
    private int Balance;
    
    static int C = 0, total=0;

    // Constructor
    Account(int accNo, int bal) {
        Account_No = accNo;
        Balance = bal;
        C++;
        total = total+bal;
    }

    int avg ;
    int avgBalance() {
        
        avg=total/C;
        return 0;
    }

    // Method to display account details
    void display() {
        System.out.println("Account No: " + Account_No);
        System.out.println("Balance: " + Balance);
        System.out.println("average:"+avg);
    }
}

public class problem1 {
    public static void main(String[] args) {
        Account a1 = new Account(101, 5000);
        a1.avgBalance();
        a1.display();
        Account a2 = new Account(102, 7000);
        a2.avgBalance();
        a2.display();
        Account a3 = new Account(103, 8000);
        a3.avgBalance();
        a3.display();
    }
}
