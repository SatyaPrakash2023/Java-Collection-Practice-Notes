/*
 * An ArrayList is like a resizable array.
 * It is part of the java.util package and implements the List interface.
 * The difference between a built-in array and an ArrayList in Java, is that the size of an array cannot be modified
 * if you want to add or remove elements to/from an array, you have to create a new one
 *  While elements can be added and removed from an ArrayList whenever you want.
 *  To use an ArrayList, you must first import it from java.util
 * */
package com.practice.CollectionPractice;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListPractice {
	public static void main(String[] args) {
		ArrayList<String> arrList=new ArrayList<String>();
		
		//Adding element in a array list
		arrList.add("Volvo");
		arrList.add("BMW");
		arrList.add("Ford");
		arrList.add("Mazda");
		arrList.add("Audi");
		arrList.add("null");
		System.out.println("Array list is ");
		System.out.println(arrList);
		System.out.println("Arraylist size is "+arrList.size());
		
		//Replacing one element from a particular location 
		arrList.set(2, "BMWX7");
		System.out.println("Array list is ");
		System.out.println(arrList);
		System.out.println("Arraylist size is "+arrList.size());
		
		//Adding element in particular position
		arrList.add(0, "Maruti800");
		System.out.println("Array list is ");
		System.out.println(arrList);
		System.out.println("Arraylist size is "+arrList.size());
		
		//Getting the element from particular position
		System.out.println("3rd index value is "+arrList.get(2));
		
		//Removing one element from a particular index
		arrList.remove(0);
		System.out.println(arrList);
		System.out.println("Arraylist size is "+arrList.size());
		
		
		//Iterating arraylist through loop
		for(String str:arrList) {
			System.out.println("Arraylist value is ");
			System.out.println(str);
		}
		
		//Sort an arrayList
		Collections.sort(arrList);
		System.out.println("After Sort list is");
		System.out.println(arrList);
		//Reverse a list 
		Collections.sort(arrList, Collections.reverseOrder());
		System.out.println(arrList);
		
		for(String str:arrList) {
			System.out.println("Arraylist value is ");
			System.out.println(str);
		}
		//Clearing all element or removing all element from arraylist
		arrList.clear();
		System.out.println("Arraylist size is "+arrList.size());
		
		
	
	}
}
