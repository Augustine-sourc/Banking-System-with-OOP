public class Main {
    public static void main(String args[]){
        Account account = new SavingsAccount("123-123-445","Augustine Frimpong", 1500, 6);
        account.deposit(300);
        System.out.println(account.getBalance());

        account.withdraw(1000);
        System.out.println(account.getBalance());

        ((SavingsAccount) account).addInterest();
        System.out.println(account.getBalance());
    }
}
