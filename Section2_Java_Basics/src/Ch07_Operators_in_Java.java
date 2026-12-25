
public class Ch07_Operators_in_Java {

	public static void main(String[] args) {
		
        System.out.println("\n<==== Arithmetic Operators ====>");
        int a = 10, b = 5;
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        System.out.println("Division (a / b): " + (a / b));
        System.out.println("Modulus (a % b): " + (a % b));
        
        System.out.println("\n<==== Assignment Operators ====>");
        int c = 10;
        System.out.println("Initial value of c: " + c);
        c += 5;
        System.out.println("After c += 5: " + c);
        c *= 2;
        System.out.println("After c *= 2: " + c);
        
        System.out.println("\n<==== Relational (Comparison) Operators ====>");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        
        System.out.println("\n<==== Logical Operators ====>");
        boolean x = true, y = false;
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        System.out.println("\n<==== Unary Operators ====>");
        int d = 5;
        System.out.println("Initial value of d: " + d);
        d++;
        System.out.println("After d++: " + d);
        d--;
        System.out.println("After d--: " + d);

        System.out.println("\n<==== Bitwise Operators ====>");
        int e = 6, f = 4;
        System.out.println("e & f (bitwise AND): " + (e & f));
        System.out.println("e | f (bitwise OR): " + (e | f));
        System.out.println("e ^ f (bitwise XOR): " + (e ^ f));
        System.out.println("~e (bitwise NOT): " + (~e));
        
        System.out.println("\n<==== Ternary Operator ====>");
        int g = (a > b) ? a : b;
        System.out.println("Ternary result (larger of a and b): " + g);


        System.out.println("\n<==== Shift Operators ====>");
        int h = 8;
        System.out.println("h << 1 (left shift): " + (h << 1));
        System.out.println("h >> 1 (right shift): " + (h >> 1));
        System.out.println("h >>> 1 (unsigned right shift): " + (h >>> 1));
        
        System.out.println("\n<==== Instanceof Operator ====>");
        String str = "Hello, World!";
        boolean result = str instanceof String;
        System.out.println("Is str an instance of String? " + result);


	}

}
