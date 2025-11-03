/*
 * A HashMap stores items in key/value pairs, where each key maps to a specific value.
 * It is part of the java.util package and implements the Map interface.
 * Instead of accessing elements by an index (like with ArrayList), you use a key to retrieve its associated value.
 * A HashMap can store many different combinations, such as:
 * String keys and Integer values
 * String keys and String values
 * 
 * */


package com.practice.CollectionPractice;

import java.util.HashMap;

public class HashMapPractice {
	public static void main(String[] args) {
	    // Create a HashMap object called capitalCities
	    HashMap<String, String> capitalCities = new HashMap<String, String>();

	    // Add keys and values (Country, City)
	    capitalCities.put("England", "London");
	    capitalCities.put("India", "New Dehli");
	    capitalCities.put("Austria", "Wien");
	    capitalCities.put("Norway", "Oslo");
	    capitalCities.put("Norway", "Oslo"); // Duplicate
	    capitalCities.put("USA", "Washington DC");
	    System.out.println("Capital of England is "+capitalCities.get("England"));
	    System.out.println(capitalCities);
	    System.out.println("HashMap size is "+capitalCities.size());
	    capitalCities.remove("England");
	    System.out.println(capitalCities);
	    System.out.println("HashMap size is "+capitalCities.size());
	    
	 // Print keys
	    for (String i : capitalCities.keySet()) {
	      System.out.println(i);
	    }
	    
	 // Print keys and values
	    for (String i : capitalCities.keySet()) {
	      System.out.println("key: " + i + " value: " + capitalCities.get(i));
	    }
	  }
}
