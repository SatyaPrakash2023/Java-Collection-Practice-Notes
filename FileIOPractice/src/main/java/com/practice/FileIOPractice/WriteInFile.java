package com.practice.FileIOPractice;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteInFile {
	public static void main(String[] args) {
		try(FileWriter obj1=new FileWriter("Demo.txt", true)) {
			
			obj1.write("My name is Satya Prakash");
			obj1.write("\n Virat kohili is a goat batsman");
			System.out.println("Sucessfully updated the file..");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Not able to write in Demo.txt file because"+e.toString());
			e.printStackTrace();
		}
		
	}
}
