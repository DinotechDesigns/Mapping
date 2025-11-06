package mapping;

import java.util.*;

public class Mapping {
    public static void main(String[] args) {
        // Step 1: Create a List (or Array)
       // List<String> languages = Arrays.asList("Java", "Python", "Django", "JavaScript");
    	String[] languages = {"Java", "Python", "Django", "JavaScript"};

        // Step 2: Create a Map
        Map<Integer, String> fruits = new HashMap<>();
        fruits.put(1, "apple");
        fruits.put(2, "Orange");
        fruits.put(3, "JavaScript");
        fruits.put(4, "Kiwi");

        // Step 3: Get all Map values as a Collection
        Collection<String> fruitValues = fruits.values();

        //containsAll

        // Step 4: Print comparison results
        System.out.println("Languages list: " + languages);
        System.out.println("Fruit map values: " + fruitValues);

        // Step 5: Print matching elements only
        System.out.println("\nMatching elements:");
        for (String lang : languages) {   //Enhanced for loop
            if (fruitValues.contains(lang)) {
                System.out.println("Found match: " + lang);
            } else {
                System.out.println("Not found: " + lang);
            }
        }
    }
}
