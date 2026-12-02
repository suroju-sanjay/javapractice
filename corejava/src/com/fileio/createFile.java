package com.fileio;

import java.io.File;
import java.io.IOException;

public class createFile {

	public static void main(String[] args) {
	try {	File f =new File("C:\\Users\\suroj\\OneDrive\\Desktop\\19-01-2026\\student.txt");
	if(f.createNewFile()) {
		System.out.println("new file created");
	}else {
		System.out.println("file already exist");
	}
	}catch(IOException e) {
		e.printStackTrace();
	}
	
	}	

}