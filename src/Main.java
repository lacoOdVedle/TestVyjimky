public class Main {
    public static void main(String[] args) throws InsufficientFundsException {
        BankAccount bankAccount = new BankAccount("Musil", 123456, 15.5);

        try {
            bankAccount.deposit(-115);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            bankAccount.withdraw(11222);
        }catch (InsufficientFundsException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        bankAccount.balance();


    }
}