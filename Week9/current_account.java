package Week9;

public class current_account extends Bank_Account{
    int overdraftlimit;
    public current_account(int accountnumber, String accountholdername, double balance, int overdraftlimit){
        super(accountnumber, accountholdername, balance);
        
        this.overdraftlimit = overdraftlimit;
        
    }
    
    public boolean withdraw(double amount){
        if(amount <= balance + overdraftlimit){
            balance = balance - amount;
            return true;
            
            
            
        }
        else{
            return false;
        }
    }
}