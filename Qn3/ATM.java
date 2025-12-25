package Qn3;

public class ATM{
    public static void main(String[] args){
        BankAccount bacc = new BankAccount(25437, 200000, "Safal");
        
        bacc.deposit(50000);
        bacc.withdraw(30000);
        
        System.out.println("Current balance in account is :" + bacc.getBalance());
        
    }
}