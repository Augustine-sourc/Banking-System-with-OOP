public class SavingsAccount extends Account{
    double interestRate;
    SavingsAccount(String accountNumber,String accountHolder,double balance,double interestRate){
        super(accountNumber,accountHolder,balance);
        this.interestRate = interestRate/100;
    }

    public void addInterest(){
        double interestAmount = this.getBalance() * interestRate;
        super.deposit(interestAmount);
    }

    @Override
    public void withdraw(double amount){
        super.withdraw(amount);
        System.out.println("withdrawal from savings account");
    }
}
