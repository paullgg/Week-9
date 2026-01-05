package Week9;

public class saving_account extends Bank_Account{
    double interest_rate;
    
    public saving_account(int accountnumber, String accountholdername, double balance, double interest_rate){
        super(accountnumber, accountholdername, balance);
        
        this.interest_rate = interest_rate;
        
    }
    
    public double calculateinterest(){
        return super.getbalance() * interest_rate / 100;
        
    }
}