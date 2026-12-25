package utilities;

public enum TransactionType {
	
	DEPOSIT("Deposit into account", 0.0),
    WITHDRAWAL("Withdrawal from account", 5.0);
	
	private String description;
    private double transactionFee;
    
	private TransactionType(String description, double transactionFee) {
		this.description = description;
		this.transactionFee = transactionFee;
	}

	public String getDescription() {
		return description;
	}

	public double getTransactionFee() {
		return transactionFee;
	}
	
	 public double calculateFinalAmount(double amount) {
	        if (this == WITHDRAWAL) {
	            return amount + transactionFee; // Adding fee for withdrawals
	        }
	        return amount; // No fee for deposits
	    }
    
	
    

}
