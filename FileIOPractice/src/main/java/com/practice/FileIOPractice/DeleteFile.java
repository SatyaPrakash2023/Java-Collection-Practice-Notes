package com.practice.FileIOPractice;

import java.io.File;

public class DeleteFile {
	public static void main(String[] args) {
		File myobj=new File("Demoi.txt");
		if(myobj.delete()) {
			System.out.println("Sucessfully deleted the file"+myobj.getName());
			System.out.println("File deleted from"+myobj.getAbsolutePath());
		}else {
			System.out.println("Failed to delete the file");
		}
	}
}
