package accounts;

import exceptions.InsufficientFundsException;
import utilities.TransactionType;

public class BankAccount {
	
	// Fields (Attributes)
    public String accountNumber;
    public double balance;
    public String accountHolderName;
    static String bankName = "ABC Bank";
    
    public static String getBankName() {
        return bankName;
    }
    
	// Method to deposit money
    public void deposit(double amount) {
    	if (amount > 0) {
    		balance += amount;
    		System.out.println("Deposited: " + amount);
    	} else {
    		System.out.println("Invalid deposit amount.");
    	}
    }

    // Method to withdraw money
//    public void withdraw(double amount) {
//    	if (amount > 0 && amount <= balance) {
//    		balance -= amount;
//    		System.out.println("Withdrawn: " + amount);
//    	} else {
//    		System.out.println("Invalid withdrawal amount or insufficient funds.");
//    	}
//    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            // Throw the custom exception if withdrawal amount exceeds balance
            throw new InsufficientFundsException("Insufficient balance. Available balance is: $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal of $" + amount + " successful. Remaining balance: $" + balance);
    }

    // Method to check the current balance
    public void checkBalance() {
    	System.out.println("Account Balance: " + balance);
    }
    
    // CHAPTER - METHOD OVERLOADING
    public void deposit(double amount, String message) {
        balance += amount;
        System.out.println(message);
        System.out.println("Deposited: $" + amount);
        System.out.println("New Balance: $" + balance);
    }

    // Overloaded method to deposit a check
    public void deposit(String checkNumber, double amount) {
        balance += amount;
        System.out.println("Deposited check #" + checkNumber + " for $" + amount);
        System.out.println("New Balance: $" + balance);
    }
    
    //CHAPTER - CONSTRUCTORS
    // Default Constructor
    public BankAccount() {
        // Calling the parameterized constructor with default values
        this("Unknown", "000000", 0.0);
    }
    
    // Parameterized Constructor (full parameters)
    public BankAccount(String accountHolderName, String accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    // Constructor with only account holder name
    public BankAccount(String accountHolderName) {
        // Calling the parameterized constructor with default balance and account number
        this(accountHolderName, "000000", 1000.0);  // Default balance and account number
    }
    
 // Final Method: Print Account Details (cannot be overridden)
    public final void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
    
    public void performTransaction(double amount, TransactionType transactionType) throws InsufficientFundsException {
        double finalAmount = transactionType.calculateFinalAmount(amount);

        if (transactionType == TransactionType.WITHDRAWAL) {
            if (finalAmount > balance) {
                throw new InsufficientFundsException("Insufficient balance. Available balance: $" + balance);
            }
            balance -= finalAmount;
            System.out.println(transactionType.getDescription() + ": $" + amount + " (Fee: $" + transactionType.getTransactionFee() + "). Remaining balance: $" + balance);
        } else if (transactionType == TransactionType.DEPOSIT) {
            balance += finalAmount;
            System.out.println(transactionType.getDescription() + ": $" + amount + ". New balance: $" + balance);
        }
    }

    
}
