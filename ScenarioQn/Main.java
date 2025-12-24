package ScenarioQn;

public class Main{
    public static void main(String[] args){
        
        BankAccount ba1 = new BankAccount(234, "Safal", 224499);
        BankAccount ba2 = new BankAccount(456, "Jonas", 224588);
        
        ba1.deposit(3000);
        ba1.withdraw(2000);
        
        ba2.deposit(4000);
        ba2.withdraw(2000);
        
        ba1.Finalbalance();
        ba2.Finalbalance();
    }
}