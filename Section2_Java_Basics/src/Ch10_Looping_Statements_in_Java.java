
public class Ch10_Looping_Statements_in_Java {

	public static void main(String[] args) {

        System.out.println("\n<==== for Loop Example ====>");
        for (int i = 0; i < 5; i++) 
        {
        	System.out.println("Iteration " + i);
        }
        
        System.out.println("\n<==== while Loop Example ====>");
        int i = 0;
        while (i < 5) {
        	System.out.println("Iteration " + i);
        	i++; 
        }
        
        System.out.println("\n<==== do-while Loop Example ====>");
        int j = 0;
        do {
            System.out.println("Iteration " + j);
            j++;
        } while (j < 5);

        
        System.out.println("\n<==== Enhanced for (for-each) Loop Example ====>");
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.println(num); 
        }

        
        System.out.println("\n<==== break Statement Example ====>");
        for (int k = 0; k < 10; k++) {
            if (k == 3) {
                break; 
            }
            System.out.println("Value: " + k);
        }

        
        System.out.println("\n<==== continue Statement Example ====>");
        for (int l = 0; l < 5; l++) {
            if (l == 2) {
                continue;  
            }
            System.out.println("Value: " + l);  
        }

        
        System.out.println("\n<==== Infinite Loop Example (Stopped manually) ====>");
        while (true) {
            System.out.println("This is an infinite loop.");
        }

	}

}
