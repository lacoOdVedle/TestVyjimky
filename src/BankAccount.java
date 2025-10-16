public class BankAccount {
    private String owner;
    private int accountNumber;
    private double balance;

    public BankAccount(String owner, int accountNumber, double balance) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        else {
            balance = amount + balance;
            System.out.println("Deposit successful");
        }

    }
    public void withdraw(double amount) throws InsufficientFundsException, IllegalArgumentException {
        if (balance < amount) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        if (amount < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdraw successful");
        }
    }
    public void balance() {
        System.out.println(balance);
    }
}
