
public class Ch11_Branching_Statements_in_Java {

	public static void main(String[] args) {
		
		System.out.println("\n<==== break Statement in a Loop ====>");
		for (int i = 0; i < 10; i++) {
			if (i == 5) {
				break; 
			}
			System.out.println("Iteration: " + i); 
		}
		
		System.out.println("\n<==== break Statement in a switch ====>");
		int day = 3;
		switch (day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday"); 
			break; 
		default:
			System.out.println("Invalid day");
		}


		System.out.println("\n<==== continue Statement in a Loop ====>");
		for (int i = 0; i < 5; i++) {
			if (i == 2) {
				continue; 
			}
			System.out.println("Iteration: " + i); 
		}


		System.out.println("\n<==== return Statement in a void Method ====>");
		checkNumber(5);
		checkNumber(-3);

		System.out.println("\n<==== return Statement with Value ====>");
		int result = addNumbers(10, 20);
		System.out.println("The sum of 10 and 20 is: " + result);

	}
	
	public static void checkNumber(int num) {
		if (num < 0) {
			return; 
		}
		System.out.println("The number is positive: " + num);
	}
	
	public static int addNumbers(int a, int b) {
		return a + b;
	}



}
