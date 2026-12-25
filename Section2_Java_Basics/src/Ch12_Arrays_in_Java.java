import java.util.ArrayList;

public class Ch12_Arrays_in_Java {

	public static void main(String[] args) {
		
		// <==== Single-Dimensional Array ====>
		System.out.println("Single-Dimensional Array:");
		int[] numbers = {10, 20, 30, 40, 50};
		System.out.println("Element at index 2: " + numbers[2]);
		for (int i = 0; i < numbers.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers[i]);
        }
		
		// <==== Two-Dimensional Array (2D Array) ====>
        System.out.println("\nTwo-Dimensional Array:");
        int[][] matrix = {
                {1, 2, 3},  // Row 0
                {4, 5, 6},  // Row 1
                {7, 8, 9}   // Row 2
            };
        System.out.println("Element at row 1, column 2: " + matrix[1][2]);
        
        for (int i = 0; i < matrix.length; i++) {  // Loop over rows
            for (int j = 0; j < matrix[i].length; j++) {  // Loop over columns
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();  // Move to the next line after printing each row
        }
		
		// <==== Three-Dimensional Array (3D Array) ====>
        System.out.println("\nThree-Dimensional Array:");
        int[][][] threeDArray = new int[2][3][4];
        threeDArray[1][2][3] = 100;
        System.out.println("Element at [1][2][3]: " + threeDArray[1][2][3]);

        // <==== Dynamic Array (ArrayList) ====>
        System.out.println("\nDynamic Array using ArrayList:");
        ArrayList<Integer> dynamicArray = new ArrayList<>();
        dynamicArray.add(10);  // Adds 10 to the ArrayList
        dynamicArray.add(20);  // Adds 20 to the ArrayList
        dynamicArray.add(30);  // Adds 30 to the ArrayList
        
        dynamicArray.remove(1);
        
        System.out.println("Elements in ArrayList: " + dynamicArray);
        
        for (int element : dynamicArray) {
            System.out.println("ArrayList element: " + element);
        }
	}

}
