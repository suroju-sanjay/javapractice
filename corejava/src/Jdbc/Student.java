package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Student {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/advjava";
		String username="root";
		String password="root";
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			Statement stmt=con.createStatement();
			String query="INSERT INTO student VALUES(2,'tharun' ,90)";
					int rows=stmt.executeUpdate(query);
			System.out.println(rows+"one row effected");
			stmt.close();
			con.close();
			
		}catch (Exception e){
			e.printStackTrace();
		}
	}

}
