import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Ch35_MapInterfaces_Hashmap_Treemap {

	public static void main(String[] args) {
		 System.out.println("Chapter 35: Map Interface");

	        // Calling HashMap demonstration
	        HashMapExample.demonstrateHashMap();
	        
	     // Calling TreeMap demonstration
	        TreeMapExample.demonstrateTreeMap();


	}
	
	// ======================================================
	// Class 1: HashMap Implementation
	// ======================================================

	class HashMapExample {

	    public static void demonstrateHashMap() {

	        System.out.println("\n===== HashMap Example =====");

	        // 1. Creating a HashMap
	        HashMap<String, Integer> ageMap = new HashMap<>();

	        // 2. Adding key-value pairs
	        ageMap.put("John", 25);
	        ageMap.put("Jane", 30);
	        ageMap.put("Jack", 35);
	        ageMap.put("Alice", 22);

	        // HashMap allows null keys and null values
	        ageMap.put(null, 40);
	        ageMap.put("Bob", null);

	        System.out.println("Original HashMap: " + ageMap);

	        // 3. Updating an existing key
	        ageMap.put("John", 28);
	        System.out.println("Updated John: " + ageMap.get("John"));

	        // 4. Retrieving a value
	        System.out.println("Jane's age: " + ageMap.get("Jane"));

	        // 5. Checking if key or value exists
	        System.out.println("Contains John? "
	                + ageMap.containsKey("John"));

	        System.out.println("Contains value 30? "
	                + ageMap.containsValue(30));

	        // 6. Iterating over key-value pairs
	        System.out.println("\nIterating over HashMap:");

	        for (Map.Entry<String, Integer> entry : ageMap.entrySet()) {
	            System.out.println(entry.getKey() + " : "
	                    + entry.getValue());
	        }

	        // 7. Accessing keys and values
	        System.out.println("\nKeys: " + ageMap.keySet());
	        System.out.println("Values: " + ageMap.values());

	        // 8. Removing an entry
	        ageMap.remove("Jack");
	        System.out.println("After removing Jack: " + ageMap);

	        // 9. Checking size
	        System.out.println("Size: " + ageMap.size());

	        // 10. Clearing the HashMap
	        ageMap.clear();
	        System.out.println("After clearing: " + ageMap);

	        // 11. Checking if empty
	        System.out.println("Is empty? " + ageMap.isEmpty());
	    }
	}
	
	
	// ======================================================
	// Class 2: TreeMap Implementation
	// ======================================================

	class TreeMapExample {

	    public static void demonstrateTreeMap() {

	        System.out.println("\n===== TreeMap Example =====");

	        // 1. Creating a TreeMap
	        TreeMap<String, Integer> ageMap = new TreeMap<>();

	        // 2. Adding key-value pairs
	        ageMap.put("John", 25);
	        ageMap.put("Jane", 30);
	        ageMap.put("Jack", 35);
	        ageMap.put("Alice", 22);
	        ageMap.put("Bob", 40);

	        // TreeMap allows null values
	        ageMap.put("David", null);

	        // Null keys are not allowed with natural ordering
	        // ageMap.put(null, 50); // NullPointerException

	        System.out.println("Original TreeMap: " + ageMap);

	        // 3. Updating an existing key
	        ageMap.put("John", 28);
	        System.out.println("Updated John: " + ageMap.get("John"));

	        // 4. Retrieving a value
	        System.out.println("Jane's age: " + ageMap.get("Jane"));

	        // 5. Checking if a key exists
	        System.out.println("Contains Jack? "
	                + ageMap.containsKey("Jack"));

	        // 6. Iterating over sorted key-value pairs
	        System.out.println("\nIterating over TreeMap:");

	        for (Map.Entry<String, Integer> entry : ageMap.entrySet()) {
	            System.out.println(entry.getKey() + " : "
	                    + entry.getValue());
	        }

	        // 7. Accessing first and last entries
	        System.out.println("\nFirst Entry: " + ageMap.firstEntry());
	        System.out.println("Last Entry: " + ageMap.lastEntry());

	        // 8. Accessing first and last keys
	        System.out.println("First Key: " + ageMap.firstKey());
	        System.out.println("Last Key: " + ageMap.lastKey());

	        // 9. Navigating between keys
	        System.out.println("Lower Key than Jane: "
	                + ageMap.lowerKey("Jane"));

	        System.out.println("Higher Key than Jane: "
	                + ageMap.higherKey("Jane"));

	        System.out.println("Floor Key of Jane: "
	                + ageMap.floorKey("Jane"));

	        System.out.println("Ceiling Key of Jane: "
	                + ageMap.ceilingKey("Jane"));

	        // 10. Range-based operations
	        System.out.println("\nSubMap (Bob to John): "
	                + ageMap.subMap("Bob", true, "John", true));

	        System.out.println("HeadMap (Before Jane): "
	                + ageMap.headMap("Jane"));

	        System.out.println("TailMap (From Jane): "
	                + ageMap.tailMap("Jane"));

	        // 11. Descending order
	        System.out.println("Descending TreeMap: "
	                + ageMap.descendingMap());

	        // 12. Removing an entry
	        ageMap.remove("Jack");
	        System.out.println("\nAfter removing Jack: " + ageMap);

	        // 13. Checking size
	        System.out.println("Size: " + ageMap.size());

	        // 14. Clearing the TreeMap
	        ageMap.clear();
	        System.out.println("After clearing: " + ageMap);

	        // 15. Checking if empty
	        System.out.println("Is empty? " + ageMap.isEmpty());
	    }
	}



}
