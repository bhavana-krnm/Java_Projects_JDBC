package BankingSystem;

class SavingsAccount extends BankAccount{

    public SavingsAccount(int accountId,String customerName,double balance){
        super(accountId,customerName,balance);
    }

    @Override
    public double calculateInterest(){
        return getBalance()*0.05;
    }
}