
package labprograms.BankAccount;

public class bankac03 {

    private double balance;

    // Setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        bankac03 b1 = new bankac03();

        b1.setBalance(5000.0);
        System.out.println("Balance: " + b1.getBalance());

        b1.setBalance(-2000.0);
        System.out.println("Balance: " + b1.getBalance());
    }
}

