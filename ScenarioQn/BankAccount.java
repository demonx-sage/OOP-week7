package ScenarioQn;

public class BankAccount{
    
    int AccountNum;
    String HolderName;
    double Balance;
    
    BankAccount(int AccountNum, String HolderName, double Balance){
        this.AccountNum = AccountNum;
        this.HolderName = HolderName;
        this.Balance = Balance;
    }
    
    void deposit(double Amount){
        Balance += Amount;
    }
    
    void withdraw(double Amount){
        if(Amount <= Balance){
            Balance -= Amount;
        }
        else{
            System.out.println("Insufficient balance "+HolderName);
        }
    }
    
    void Finalbalance(){
        System.out.println("Account Holder : "+HolderName);
        System.out.println("Account Number : "+AccountNum);
        System.out.println("Current Balance : "+Balance);
        System.out.println();
    }
}