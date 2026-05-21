//Bank Account Class

public class BankAccount {
//Name of Account holder

    String accountHolder;

    // Balance is private for encapsulation
    private int balance = 0;
    // Constructor
    BankAccount(String accountHolder) {

        this.accountHolder = accountHolder;

        System.out.println("Account Holder: " + accountHolder);
    }
//  Method to deposit money

    void deposit(int amount) throws InvalidBalanceException {

        // Negative amount not allowed
        if (amount < 0) {

            throw new InvalidBalanceException("Invalid amount");
        }

        balance += amount;

        System.out.println("You deposited Rs. " + amount);
    }

    //Method to withdraw money
    void withdraw(int amount) throws InvalidBalanceException {

        // Prevent  withdrawal if money is low
        if (amount > balance) {

            throw new InvalidBalanceException("You don't have sufficient money");
        }

        balance -= amount;

        System.out.println("You withdrew Rs. " + amount);
    }
    //Method to display current balance
    void display() {

        System.out.println("Balance: " + balance);
    }
}




