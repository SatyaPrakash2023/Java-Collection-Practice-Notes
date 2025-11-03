package com.practice.FileIOPractice;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileInformation {
	public static void main(String[] args) {
		File myobj=new File("Demo.txt");
		if(myobj.exists()) {
			System.out.println("File name is"+myobj.getName());
			System.out.println("File location is"+myobj.getAbsolutePath());
			System.out.println("in File can write"+myobj.canWrite());
			System.out.println("File length is"+myobj.length());
		}
	}
}
