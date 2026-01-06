public class BankAccount{
    int accountNumber;
    double balance;
    public void deposit (double amount){
        balance+= amount;
        System.out.println("Your balance after your deposit of $"+amount+" = $"+balance);
    }
    public void withdraw(double amount){
        if(amount<=balance){
             balance-= amount;
             System.out.println("Your balace after your $"+amount+ " withdraw = $"+balance);
        } else{
            System.out.println("Insufficient balance! Cannot withdraw $" + amount);
        }
       
        
    }
    public void checkBalance(){
        System.out.println("your current balance = $"+balance);
    }
    public static void main(String[] args){
        BankAccount b = new BankAccount();
        b.accountNumber = 12345678;
        System.out.println("Account number= "+b.accountNumber);
        b.balance = 2000;
        b.deposit(5000);
        b.withdraw(2500);
        b.checkBalance();
        
    

    }
}