public class BankApp {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(500);
        System.out.println("Balance: $" + acc.getBalance());
        try {
            acc.withdraw(200); System.out.println("Withdraw $200.0. Remaining: $" + acc.getBalance()); }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage()); }
        try {
            acc.withdraw(400); System.out.println("Withdraw $400.0. Remaining: $" + acc.getBalance()); }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage()); }
        try {
            acc.withdraw(100); System.out.println("Withdraw $100.0. Remaining: $" + acc.getBalance()); }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage()); }
    }
}
