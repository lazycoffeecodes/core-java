
public class Ch06_Variables_in_Java {

	public static void main(String[] args) {
		
		int count_i; 
		//System.out.println("count_i before Initialization\t: " + count_i); 
		count_i = 5;  
		System.out.println("count_i after Initlization\t: " + count_i); 
		
		int count_j = 15;  
		System.out.println("count_j value Initlization\t: " + count_j);  // Outputs 15

		count_j = count_j + 10;
		System.out.println("count_j value after Reassign/update\t: " + count_j);

		
		final int MAX_COUNT = 100;  
		System.out.println("MAX_COUNT value\t: " + MAX_COUNT);
		//MAX_COUNT= 50;
		
		int numberOfStudents = 30;  
		System.out.println("numberOfStudents value \t: " + numberOfStudents);  // Outputs 30

		int totalAmount; 
		//int TotalAmount;
		
		int sum = 0; 
		sum = count_i + count_j;
		System.out.println("sum value\t: " + sum);

	}

}
