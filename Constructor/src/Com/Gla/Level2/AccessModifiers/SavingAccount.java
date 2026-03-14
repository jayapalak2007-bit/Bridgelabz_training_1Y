package Com.Gla.Level2.AccessModifiers;

public class SavingAccount extends BankAccount {

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + accountHolder);
        System.out.println("Balance: " + getBalance());
    }
}
