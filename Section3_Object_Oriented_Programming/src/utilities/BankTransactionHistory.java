package utilities;

import java.util.ArrayList;

public class BankTransactionHistory {
	
	 private ArrayList<Double> transactionAmounts;

	 public BankTransactionHistory(ArrayList<Double> transactionAmounts) {
		super();
		this.transactionAmounts = transactionAmounts;
	 } 
	 
	 
	 
	 public BankTransactionHistory() {
		 this.transactionAmounts = new ArrayList<>();
	}



	 public void addTransaction(double amount) {
	        transactionAmounts.add(amount);  // Autoboxing: primitive 'double' is automatically converted to 'Double'
	        System.out.println("Transaction of $" + amount + " added.");
	    }
	 
	 public double calculateTotalTransactions() {
	        double total = 0.0;

	        for (Double transaction : transactionAmounts) {
	            total += transaction;  // Unboxing: 'Double' is automatically converted to 'double'
	        }

	        return total;
	    }
	 
	 public void printTransactionHistory() {
	        System.out.println("Transaction History:");
	        for (Double transaction : transactionAmounts) {
	            System.out.println("$" + transaction);  // Unboxing: Double to double for display
	        }
	    }


}
