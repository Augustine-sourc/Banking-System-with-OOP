public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    Account(String accountNumber,String accountHolder,double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public String getAccountHolder(){
        return accountHolder;
    }

    public double getBalance(){
        return balance;
    }

    void setBalance(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            setBalance(amount + getBalance());
        }
    }

    public void withdraw(double amount){
        if(amount <= this.balance){
            setBalance(getBalance() - amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }


}
