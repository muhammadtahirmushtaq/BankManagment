 public class BankAccountImp1 implements BankIntf{
    private double Balance;
    public void deposit(double amount){
        Balance+=amount;
    }
    public void withdraw(double amount){
        if(Balance<=amount){
            Balance-=amount;
        }
        else{
            System.out.println("insufficient balance");
        }
    }
    public double getBalance(){
        return Balance;
    }
}