import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

public class Ch36_Iterators_ForEachLoop {

	public static void main(String[] args) {
		
		// 1. Demonstrating Iterator
        IteratorExample.demonstrateIterator();
        
        // 2. Demonstrating ListIterator
        ListIteratorExample.demonstrateListIterator();
        
     // 3. Demonstrating For-Each Loop
        ForEachExample.demonstrateForEach();




		
	}
}

//======================================================
		// Class 1: Iterator Implementation
		// ======================================================

		class IteratorExample {

		    public static void demonstrateIterator() {

		        System.out.println("\n===== Iterator Example =====");

		        // 1. Creating an ArrayList
		        List<String> names = new ArrayList<>();

		        names.add("John");
		        names.add("Jane");
		        names.add("Jack");
		        names.add("Alice");
		        names.add("Bob");

		        System.out.println("Original List: " + names);

		        // 2. Creating an Iterator
		        Iterator<String> iterator = names.iterator();

		        // 3. Forward traversal using hasNext() and next()
		        System.out.println("\nForward Traversal:");

		        while (iterator.hasNext()) {

		            String name = iterator.next();
		            System.out.println(name);

		            // 4. Safely removing an element
		            if (name.equals("Jack")) {
		                iterator.remove();
		                System.out.println("Removed: " + name);
		            }
		        }

		        // 5. Displaying the updated list
		        System.out.println("\nAfter Removal: " + names);

		        // 6. Using Iterator with a Set
		        Set<Integer> numbers = new HashSet<>();

		        numbers.add(10);
		        numbers.add(20);
		        numbers.add(30);

		        Iterator<Integer> setIterator = numbers.iterator();

		        System.out.println("\nIterating over a Set:");

		        while (setIterator.hasNext()) {
		            System.out.println(setIterator.next());
		        }

		        // 7. Using Iterator with a Map
		        Map<String, Integer> ageMap = new HashMap<>();

		        ageMap.put("John", 25);
		        ageMap.put("Jane", 30);
		        ageMap.put("Jack", 35);

		        Iterator<Map.Entry<String, Integer>> mapIterator =
		                ageMap.entrySet().iterator();

		        System.out.println("\nIterating over a Map:");

		        while (mapIterator.hasNext()) {

		            Map.Entry<String, Integer> entry =
		                    mapIterator.next();

		            System.out.println(entry.getKey()
		                    + " : " + entry.getValue());
		        }
		    }
		}


	
	
	
	// ======================================================
	// Class 2: ListIterator Implementation
	// ======================================================

	class ListIteratorExample {

	    public static void demonstrateListIterator() {

	        System.out.println("\n===== ListIterator Example =====");

	        // 1. Creating a LinkedList
	        List<String> names = new LinkedList<>();

	        names.add("John");
	        names.add("Jane");
	        names.add("Jack");

	        System.out.println("Original List: " + names);

	        // 2. Creating a ListIterator
	        ListIterator<String> listIterator =
	                names.listIterator();

	        // 3. Forward traversal
	        System.out.println("\nForward Traversal:");

	        while (listIterator.hasNext()) {
	            System.out.println(listIterator.next());
	        }

	        // 4. Backward traversal
	        System.out.println("\nBackward Traversal:");

	        while (listIterator.hasPrevious()) {
	            System.out.println(listIterator.previous());
	        }

	        // 5. Replacing an element using set()
	        System.out.println("\nReplacing Jane with Janet:");

	        while (listIterator.hasNext()) {

	            String name = listIterator.next();

	            if (name.equals("Jane")) {
	                listIterator.set("Janet");
	            }
	        }

	        System.out.println("After Replacement: " + names);

	        // 6. Adding an element using add()
	        // Cursor is currently at the end of the list
	        listIterator.add("Alice");

	        System.out.println("\nAfter Adding Alice: " + names);

	        // 7. Removing an element using remove()
	        // Create a new iterator starting at index 0
	        listIterator = names.listIterator();

	        while (listIterator.hasNext()) {

	            String name = listIterator.next();

	            if (name.equals("Jack")) {
	                listIterator.remove();
	            }
	        }

	        System.out.println("After Removing Jack: " + names);

	        // 8. Accessing iterator positions
	        System.out.println("\nNext Index: "
	                + listIterator.nextIndex());

	        System.out.println("Previous Index: "
	                + listIterator.previousIndex());

	        // 9. Final list
	        System.out.println("Final List: " + names);
	    }
	}
	
	// ======================================================
	// Class 3: For-Each Loop Implementation
	// ======================================================

	class ForEachExample {

	    public static void demonstrateForEach() {

	        System.out.println("\n===== For-Each Loop Example =====");

	        // 1. Creating an ArrayList
	        List<String> names = new ArrayList<>();

	        names.add("John");
	        names.add("Jane");
	        names.add("Jack");
	        names.add("Alice");

	        // 2. Iterating over a List
	        System.out.println("\nFor-Each with List:");

	        for (String name : names) {
	            System.out.println(name);
	        }

	        // 3. Creating a Set
	        Set<Integer> numbers = new HashSet<>();

	        numbers.add(10);
	        numbers.add(20);
	        numbers.add(30);
	        numbers.add(40);

	        // 4. Iterating over a Set
	        System.out.println("\nFor-Each with Set:");

	        for (Integer number : numbers) {
	            System.out.println(number);
	        }

	        // 5. Creating a Map
	        Map<String, Integer> ageMap = new HashMap<>();

	        ageMap.put("John", 25);
	        ageMap.put("Jane", 30);
	        ageMap.put("Jack", 35);

	        // 6. Iterating over a Map
	        System.out.println("\nFor-Each with Map:");

	        for (Map.Entry<String, Integer> entry
	                : ageMap.entrySet()) {

	            System.out.println(entry.getKey()
	                    + " : " + entry.getValue());
	        }

	        // 7. Iterating over an Array
	        int[] scores = {85, 90, 75, 95};

	        System.out.println("\nFor-Each with Array:");

	        for (int score : scores) {
	            System.out.println(score);
	        }

	        // 8. Demonstrating read-only traversal
	        System.out.println("\nReading Elements:");

	        for (String name : names) {
	            System.out.println("Name: " + name);
	        }

	        System.out.println("\nFinal List: " + names);
	    }
	}