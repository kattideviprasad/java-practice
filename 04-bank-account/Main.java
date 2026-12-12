class BankAccount { // A blueprint for making bank accounts
    private String owner; // The name of the account owner
    private double balance; // The money in the account (hidden from other classes)

    BankAccount(String owner) { // Constructor: runs when we open a new account
        this.owner = owner; // Save the owner name
        this.balance = 0; // A new account starts with zero money
    } // End of constructor

    String getOwner() { // Lets others read the owner name
        return owner; // Give back the owner name
    } // End of getOwner method

    double getBalance() { // Lets others read the balance, but not change it
        return balance; // Give back the balance
    } // End of getBalance method

    void deposit(double amount) { // Puts money into the account
        if (amount <= 0) { // Zero or negative money is not allowed
            throw new IllegalArgumentException("Amount must be more than zero"); // Stop and report the problem
        } // End of if
        balance = balance + amount; // Add the money
    } // End of deposit method

    void withdraw(double amount) { // Takes money out of the account
        if (amount <= 0) { // Zero or negative money is not allowed
            throw new IllegalArgumentException("Amount must be more than zero"); // Stop and report the problem
        } // End of if
        if (amount > balance) { // Is it more than what we have?
            throw new IllegalArgumentException("Not enough balance"); // Stop, no overdraft allowed
        } // End of if
        balance = balance - amount; // Take the money out
    } // End of withdraw method
} // End of BankAccount class

public class Main { // This class runs the program
    public static void main(String[] args) { // Java starts running from here
        BankAccount account = new BankAccount("Asha"); // Open a new account for Asha
        System.out.println("Account owner: " + account.getOwner()); // Print the owner name

        account.deposit(1000); // Put in 1000
        System.out.println("After deposit of 1000: " + account.getBalance()); // Print the balance

        account.withdraw(300); // Take out 300
        System.out.println("After withdraw of 300: " + account.getBalance()); // Print the balance

        try { // Try something that may fail
            account.withdraw(5000); // Try to take out too much money
        } catch (IllegalArgumentException e) { // Come here if it fails
            System.out.println("Withdraw of 5000 failed: " + e.getMessage()); // Print the reason
        } // End of try-catch

        try { // Try something that may fail
            account.deposit(-50); // Try to put in negative money
        } catch (IllegalArgumentException e) { // Come here if it fails
            System.out.println("Deposit of -50 failed: " + e.getMessage()); // Print the reason
        } // End of try-catch

        System.out.println("Final balance: " + account.getBalance()); // Balance is safe and unchanged
    } // End of main method
} // End of Main class
