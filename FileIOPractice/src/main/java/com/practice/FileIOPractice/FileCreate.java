package com.practice.FileIOPractice;

import java.io.File;
import java.io.IOException;

public class FileCreate {
	public static void main(String[] args) {
		File newobj=new File("Demo.txt");
		try {
			if(newobj.exists()&&newobj.canRead()) {
				System.out.println("File is there and we have access to read or write..");
			}
			else if(newobj.createNewFile()) {
				System.out.println("File created sucessfully..");
			}else {
				System.out.println("File is already exists in this location...");
			}
		}catch (IOException e) {
			
			System.out.println("Exception got while performing create file."+e.toString());
			e.printStackTrace();
		}
	}
}
