public class BankAccountCon{
    String accountNumber;
    double balance;
    // // Default constructor --- balance = 0
    public BankAccountCon(){
        accountNumber = "Unknown";
        balance = 0;
    }
    // // Parameterized constructor --- set initial balance
    public BankAccountCon(String accountNumber, double initialBalance){
        this.accountNumber= accountNumber;
        balance = initialBalance;   
    }
    // // deposit method
    public void deposit(double amount){
        balance+= amount;
    System.out.println("Deposited amount: "+amount);
    }
    //    // withdraw method

    public void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Withdrawn: $"+amount);
        }else {
            System.out.println("Sorry you don't have enough amount in your account! please withdaw the amounts <= $"+balance);
        
        }
    }
    //   displayBalance method
    public void display(){
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Current Balance: $"+balance);
    }
    public static void main (String[] args){
        //// Using default constructor
        BankAccountCon acc1 = new BankAccountCon();
        acc1.display();
        System.out.println("--------------------------");

        // Using parameterized constructor
        BankAccountCon acc2 = new BankAccountCon("ADE-0025436",6000);
    
        acc2.deposit(2000);
        acc2.withdraw(1000);
        
        acc2.display();

    }

}