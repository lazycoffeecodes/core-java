
public class Ch08_Expressions_in_Java {

	public static void main(String[] args) {
		
        System.out.println("\n<==== Arithmetic Expressions ====>");
        int a = 5, b = 3;
        int sum = a + b;
        int product = a * b;
        System.out.println("Sum of a and b: " + sum);
        System.out.println("Product of a and b: " + product);

        System.out.println("\n<==== Relational Expressions ====>");
        int x = 10, y = 5;
        boolean isGreater = x > y;
        boolean isEqual = x == y;
        System.out.println("Is x greater than y? " + isGreater);
        System.out.println("Is x equal to y? " + isEqual);

        System.out.println("\n<==== Logical Expressions ====>");
        boolean condition1 = true, condition2 = false;
        boolean logicalAnd = condition1 && condition2;
        boolean logicalOr = condition1 || condition2;
        System.out.println("Logical AND result: " + logicalAnd);
        System.out.println("Logical OR result: " + logicalOr);

        System.out.println("\n<==== Assignment Expressions ====>");
        int c = 10;
        c += 5;
        System.out.println("Updated value of c: " + c);
        
        System.out.println("\n<==== Conditional (Ternary) Expressions ====>");
        int max = (a > b) ? a : b;
        System.out.println("Max of a and b: " + max);

        System.out.println("\n<==== Bitwise Expressions ====>");
        int bitwiseAnd = a & b;
        int bitwiseOr = a | b;
        System.out.println("Bitwise AND of a and b: " + bitwiseAnd);
        System.out.println("Bitwise OR of a and b: " + bitwiseOr);
        
        System.out.println("\n<==== Cast Expressions ====>");
        double d = 9.8;
        int intValue = (int) d;
        System.out.println("Cast double to int: " + intValue);

        System.out.println("\n<==== Instanceof Expressions ====>");
        String str = "Hello, World!";
        boolean isString = str instanceof String;
        System.out.println("Is str an instance of String? " + isString);

        System.out.println("\n<==== Array Access Expressions ====>");
        int[] arr = {10, 20, 30};
        int secondElement = arr[1];
        System.out.println("Second element of the array: " + secondElement);

        System.out.println("\n<==== Method Call Expressions ====>");
        int maxResult = Math.max(a, b);
        System.out.println("Max of a and b using Math.max: " + maxResult);

        System.out.println("\n<==== New Object Expressions ====>");
        String newStr = new String("Hello, Java!");
        System.out.println("New String object: " + newStr);


	}

}
