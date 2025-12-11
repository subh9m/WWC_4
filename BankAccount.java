class Bank{
    private int balance;

    public void deposit(int amount){
        balance+=amount;
    }

    public void withdraw(int amount){
        if(amount > balance){
            System.out.println("Insufficient Balance");
        } else{
            balance -= amount;
        }
    }

    public void showBalance(){
        System.out.println("Available balance: " + balance);
    }
}
public class BankAccount {
    public static void main(String[] args){
        System.out.println("Bank Account");
        Bank bank = new Bank();
        bank.deposit(200);
        bank.showBalance();
        bank.withdraw(50);
        bank.showBalance();
    }
}
