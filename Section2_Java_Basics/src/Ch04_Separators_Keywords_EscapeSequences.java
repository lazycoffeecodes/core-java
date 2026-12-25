
public class Ch04_Separators_Keywords_EscapeSequences {

	public static void main(String[] args) {
		
		int a = 5, b = 10, c = 15;
		
		System.out.println("Sum of a, b, and c: " + (a + b + c));
		
		if(a > b) {
        	// Period . is used to call the 'println' method of System.out
        	System.out.println("a > b");
        } else {
        	System.out.println("a <= b");
        }

        System.out.println("New Line: First Line \n Second Line");

        System.out.println("Tab text: Tabbed\tText");

        System.out.println("Backslash: This is a backslash: \\");
        
        System.out.println("Quotes: \"Hello World\"");

        System.out.println("Unicode Copyright character: \u00A9");

        System.out.println("Unicode Sigma character: \u03A3");

	}

}
