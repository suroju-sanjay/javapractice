package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class studentsJdbs {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	try {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/advjava","root","root");
		String insertQuery =
			    "INSERT INTO students (id, name, age, course) VALUES (?, ?, ?, ?)";
	PreparedStatement ps=con.prepareStatement(insertQuery);
	System.out.println("entyer student id:");
	int id=sc.nextInt();
	sc.nextLine();
	System.out.println("enter student name: ");
	String name=sc.next();
	System.out.println("enter student age: ");
	int age=sc.nextInt();
	sc.nextLine();
	System.out.println("enter course: ");
	String course=sc.nextLine();
	ps.setInt(1,id);
	ps.setString(2, name);
	ps.setInt(3, age);
	ps.setString(4, course);
	int result=ps.executeUpdate();
	if(result>0) {
		System.out.println("STUDENT INSERTED SUCCESSFULLY!");
	}
	String selectQuery="select * from students";
	PreparedStatement ps2=con.prepareStatement(selectQuery);
	ResultSet rs=ps2.executeQuery();
	System.out.println("\n student records: ");
	System.out.println("---------------------------");
	while(rs.next()) {
		System.out.println("id:"+rs.getInt("id"));
		System.out.println("name:"+rs.getString("name"));
		System.out.println("age:"+rs.getInt("age"));
		System.out.println("course: "+rs.getString("course"));
		System.out.println("--------------------------------");
		
	}
	rs.close();
	ps.close();
	ps2.close();
	con.close();
	sc.close();
	
	
	
	
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
