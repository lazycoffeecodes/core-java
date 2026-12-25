import java.util.ArrayList;
import java.util.LinkedList;

public class Ch33_ListInterfaces_ArrayList_LinkedList {

	public static void main(String[] args) {
		
		 arrayListExample();
		 linkedListExample();

	}
	
	 public static void arrayListExample() {
	        // Creating an ArrayList
	        ArrayList<String> names = new ArrayList<>();

	        // Adding elements to the ArrayList
	        names.add("ArrayList_Name1");
	        names.add("ArrayList_Name2");
	        names.add("ArrayList_Name3");

	        // Accessing elements by index
	        System.out.println("ArrayList - Element at index 1: " + names.get(1));  // Output: ArrayList_Name2

	        // Modifying elements
	        names.set(1, "ArrayList_NameUpdated_1");

	        // Iterating over the ArrayList
	        System.out.println("ArrayList - Updated List:");
	        for (String name : names) {
	            System.out.println(name);
	        }

	        // Removing an element
	        names.remove(2);
	        System.out.println("ArrayList after removal: " + names);  
	    }
	 
	 public static void linkedListExample() {
	        // Creating a LinkedList
	        LinkedList<String> names = new LinkedList<>();

	        // Adding elements to the LinkedList
	        names.add("LinkedList_Name1");
	        names.add("LinkedList_Name1");
	        names.add("LinkedList_Name1");

	        // Adding an element at the beginning
	        names.addFirst("LinkedList_Name_AddedFirst");

	        // Adding an element at the end
	        names.addLast("LinkedList_Name_AddedLast");

	        // Accessing elements
	        System.out.println("LinkedList - First element: " + names.getFirst());  // Output: Emily
	        System.out.println("LinkedList - Last element: " + names.getLast());    // Output: Mike

	        // Removing elements from both ends
	        names.removeFirst();
	        names.removeLast();

	        // Iterating over the LinkedList
	        System.out.println("LinkedList - Updated List:");
	        for (String name : names) {
	            System.out.println(name);
	        }
	    }




}
