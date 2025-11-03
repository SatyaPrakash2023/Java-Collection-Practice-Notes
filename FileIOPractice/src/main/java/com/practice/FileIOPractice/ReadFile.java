package com.practice.FileIOPractice;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {
	public static void main(String[] args) {
		File obj2=new File("Demo.txt");
		try(Scanner sc=new Scanner(obj2)){
			while (sc.hasNextLine()) {
		        String data = sc.nextLine();
		        System.out.println(data);
		      }
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
