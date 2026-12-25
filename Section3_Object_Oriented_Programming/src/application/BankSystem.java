package application;
import accounts.BankAccount;
import accounts.CheckingAccount;
import accounts.PremiumBankAccount;
import accounts.SavingsAccount;
import accounts.SavingsAccountPrint;
import customers.CustomerDetails;
import exceptions.InsufficientFundsException;
import services.CreditCardPayment;
import services.EmailNotification;
import services.LightBillPayment;
import services.NotificationService;
import services.PaymentServiceInterface;
import services.SMSNotification;
import utilities.BankTransactionHistory;
import utilities.BankUtils;
import utilities.TransactionType;

public class BankSystem {

	public static void main(String[] args) throws InsufficientFundsException {
		
		BankAccount simpleBankObject = new BankAccount();
		
		simpleBankObject.accountNumber = "123456789";
		simpleBankObject.balance = 1000;
		simpleBankObject.accountHolderName = "LazyCoffeeTutorials";
		
		simpleBankObject.deposit(1000); 
		simpleBankObject.checkBalance(); 
		
		simpleBankObject.withdraw(750);  
		simpleBankObject.checkBalance();
		
		System.out.println("Bank Name: " + BankAccount.getBankName());
		
		System.out.println("---------- CHAPTER - METHOD OVERLOADING -----------");
		simpleBankObject.deposit(100.0);  // Simple deposit
	    simpleBankObject.deposit(200.0, "Savings");  // Deposit with a message
	    simpleBankObject.deposit("CHK123456", 500.0);  // Deposit via check
	    simpleBankObject.checkBalance();
	    
	    System.out.println("---------- CHAPTER - CONSTRUCTORS -----------");
        BankAccount defaultAccount = new BankAccount();
        defaultAccount.checkBalance(); // Should show default values

        BankAccount customAccount = new BankAccount("LazyCoffee", "24", 1500);
        customAccount.checkBalance(); // Should show initialized values

        BankAccount simpleAccount = new BankAccount("SimpleUser");
        simpleAccount.checkBalance(); // Should show default balance and account number
        
        // Inheritance
        System.out.println("---------- CHAPTER - INHERITANCE -----------");
        SavingsAccount savingsAccount = new SavingsAccount("LazyCoffee SavingsAccount", "789456", 2000.0, 5.0);
        savingsAccount.checkBalance();
        savingsAccount.applyInterest();  // Apply interest and check balance again
        savingsAccount.checkBalance();
        
        CheckingAccount checkingAccount = new CheckingAccount("LazyCoffee CheckingAccount", "654321", 1000.0, 500.0);
        checkingAccount.checkBalance();
        checkingAccount.withdraw(1200);  // Withdraw within overdraft limit
        checkingAccount.checkBalance();
        checkingAccount.withdraw(500);  // Exceed overdraft limit
        checkingAccount.checkBalance();
        
        SavingsAccountPrint printableSavingsAccount = new SavingsAccountPrint("LazyCoffee Print Savings","555888",3000.0,4.5,25.0);
        printableSavingsAccount.checkBalance();
        printableSavingsAccount.applyInterest();
        printableSavingsAccount.checkBalance();
        printableSavingsAccount.printSavingsAccount();

        System.out.println("---------- CHAPTER - FINAL CLASS AND FINAL METHODS -----------");
        // Final Class: PremiumBankAccount
        PremiumBankAccount premiumAccount = new PremiumBankAccount("RichUser", "987654", 10000.0);
        premiumAccount.deposit(2000);
        premiumAccount.printStatement(); // Final method from PremiumBankAccount class
        premiumAccount.withdraw(5000);
        premiumAccount.printStatement();
        
        //calling final method from BankAcccount class
        simpleBankObject.printAccountDetails();
        customAccount.printAccountDetails();
        savingsAccount.printAccountDetails();
        checkingAccount.printAccountDetails();
        
        
        System.out.println("---------- CHAPTER - PACKAGES -----------");
        CustomerDetails firstCustomer = new CustomerDetails("lazyCoffeePack", "India", "LazycoffeeNominee");
        System.out.println(firstCustomer.toString());
        
        BankUtils bankUtil = new BankUtils();
        bankUtil.printAccountSummary(simpleBankObject);
        bankUtil.printAccountSummary(customAccount);
        bankUtil.printAccountSummary(savingsAccount);
        bankUtil.printAccountSummary(checkingAccount);
        
        
        System.out.println("---------- CHAPTER - INTERFACES -----------");
        PaymentServiceInterface paymentOne = new CreditCardPayment();
        paymentOne.processPayment(900);
        
        PaymentServiceInterface paymentTwo = new LightBillPayment();
        paymentTwo.processPayment(500);
        
        
        System.out.println("---------- CHAPTER - ABSTRACT CLASS -----------");
        NotificationService emailNotification = new EmailNotification("john@example.com", "Deposit of $500 successful.");
        emailNotification.sendNotification();
        
        NotificationService smsNotification = new SMSNotification("123-456-7890", "Withdrawal of $600 processed.");
        smsNotification.sendNotification();
        
        System.out.println("---------- CHAPTER - EXCEPTION HANDLING -----------");
        SavingsAccount exceptionSavingAccount = new SavingsAccount("LazyCoffeeException", "17765883", 450, 3.5);
        
        try {
            // Attempt to withdraw more than the balance in SavingsAccount
            exceptionSavingAccount.withdraw(700);
        } catch (InsufficientFundsException e) {
            // Catch and handle the custom exception
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("---------- CHAPTER - ENUMS -----------");

        // Creating a bank account with initial balance
        BankAccount account = new BankAccount("John Doe", "123456789", 500);

        try {
            // Perform a deposit transaction
            account.performTransaction(200, TransactionType.DEPOSIT);

            // Perform a withdrawal transaction with a fee
            account.performTransaction(100, TransactionType.WITHDRAWAL);

            // Attempt to withdraw more than the balance (this will trigger the custom exception)
            account.performTransaction(600, TransactionType.WITHDRAWAL);

        } catch (InsufficientFundsException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
        
        System.out.println("---------- CHAPTER - TYPE WRAPPERS, AUTOBOXING, UNBOXING -----------");
        
        // Create a BankTransactionHistory object
        BankTransactionHistory transactionHistory = new BankTransactionHistory();

        // Add some transactions using autoboxing
        transactionHistory.addTransaction(50.0);  // Autoboxing double -> Double
        transactionHistory.addTransaction(150.0);
        transactionHistory.addTransaction(200.0);

        // Print the transaction history
        transactionHistory.printTransactionHistory();

        // Calculate and display the total of all transactions
        double total = transactionHistory.calculateTotalTransactions();  // Unboxing Double -> double
        System.out.println("Total transactions: $" + total);
		
	}

}
