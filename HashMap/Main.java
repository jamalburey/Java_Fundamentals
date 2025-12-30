package java_essentials.HashMap;

import java.util.HashMap;

/* Demonstrates basic usage of HashMap in Java */
public class Main {
    public static void main(String[] args) {

        /* HashMap = A data structure that stores key-value pairs.
                     Keys are unique, but values can be duplicated.
                     Does not maintain any order but is memory efficient. 
                     Syntax: HashMap<Key, Value> */

        HashMap<String, Double> map = new HashMap<>();

        // Adding key-value pairs
        map.put("Apple", 0.25);
        map.put("Mango", 0.50);
        map.put("Orange", 0.75);
        map.put("Coconut", 1.00);

        // Accessing elements
        System.out.println(map.get("Coconut"));          // 1.0
        System.out.println(map.containsKey("banana"));  // false
        System.out.println(map.containsKey("Orange"));  // true

        // Conditional access
        if (map.containsKey("Apple")) {
            System.out.println(map.get("Apple"));       // 0.25
        }

        System.out.println(map.containsValue(1.00));    // true
        System.out.println(map.size());                 // 4

        // Iterating through keys
        for (String key : map.keySet()) {
            System.out.println(key + " : $" + map.get(key));
        }

        // Print the entire map
        System.out.println(map);
    }
}
