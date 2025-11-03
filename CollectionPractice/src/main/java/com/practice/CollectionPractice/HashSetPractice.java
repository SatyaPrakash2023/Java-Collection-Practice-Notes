/*
 * A HashSet is a collection of elements where every element is unique.
 * It is part of the java.util package and implements the Set interface.
 *Duplicate values are not counted - only unique elements are included in the size.
 * 
 * 
 * */
package com.practice.CollectionPractice;

import java.util.HashSet;

public class HashSetPractice {
	public static void main(String[] args) {
	    HashSet<String> cars = new HashSet<String>();
	    cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("BMW");  // Duplicate
	    cars.add("Mazda");
	    System.out.println(cars);
	  }
}
