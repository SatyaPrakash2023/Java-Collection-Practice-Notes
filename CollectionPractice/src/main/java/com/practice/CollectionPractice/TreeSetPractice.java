/*
 * A TreeSet is a collection that stores unique elements in sorted order.
 * It is part of the java.util package and implements the Set interface.
 * Unlike HashSet, which has no order, TreeSet keeps its elements sorted automatically.
 * The elements will be sorted automatically (e.g., [BMW, Ford, Mazda, Volvo]).
 * 
 * */

package com.practice.CollectionPractice;

import java.util.TreeSet;

public class TreeSetPractice {
	public static void main(String[] args) {
	    TreeSet<String> cars = new TreeSet<>();
	    cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("BMW");  // Duplicate
	    cars.add("Mazda");

	    System.out.println(cars);
	  }
}
