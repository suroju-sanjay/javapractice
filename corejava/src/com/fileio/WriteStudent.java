package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class WriteStudent {

	public static void main(String[] args) throws IOException {
		try {
			FileWriter fw = new FileWriter("C:\\Users\\suroj\\OneDrive\\Desktop\\19-01-2026\\student1.txt");
			fw.write("student id:101\n");
			fw.write("student name :sanjay\n");
			fw.write("course :java\n");
			fw.write("batch :77\n");
			fw.close();
			System.out.println("student details written successfully");
			System.out.println();
		} catch (IOException e) {
			System.out.println("error occured" + e.getMessage());
		}

	}

}
