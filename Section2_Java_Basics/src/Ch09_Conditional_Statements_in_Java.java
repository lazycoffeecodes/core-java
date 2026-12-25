
public class Ch09_Conditional_Statements_in_Java {

	public static void main(String[] args) {
		
        System.out.println("\n<==== if Statement Example ====>");
        int number = 4;
        if (number > 5)
        {
        	System.out.println("The number is greater than 5.");
        }
        
        System.out.println("\n<==== if-else Statement Example ====>");
        if (number > 5)
        {
        	System.out.println("The number is greater than 5.");
        }
        else
        {
        	System.out.println("The number is smaller than 5.");
        }
        
        System.out.println("\n<==== if-else if-else Statement Example ====>");
        if (number == 0)
        {
        	System.out.println("The number is zero.");

        }
        else if (number > 0 && number <= 5)
        {
        	System.out.println("The number is between 1 and 5.");

        }
        else if (number > 5 && number <= 10)
        {
        	System.out.println("The number is between 6 and 10.");
        }
        else
        {
        	System.out.println("The number is greater than 10.");

        }
        
        System.out.println("\n<==== switch Statement Example ====>");
        int day = 3;
        switch (day)
        {
        	case 1:
        		System.out.println("Monday");
        		break;
        	case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Weekend");
        }
        
        System.out.println("\n<==== Ternary Operator Example ====>");
        int age = 20;
        String message = (age >= 18) ? "You are an adult." : "You are a minor.";
        System.out.println(message);

	}

}
