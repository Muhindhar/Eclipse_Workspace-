package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String dburl = "jdbc:mysql://localhost:3306/testdb";
	        String username = "root";
	        String password = "root123";
	        
	        try(Connection conn = DriverManager.getConnection(dburl, username, password)){
	        	String sql = "UPDATE Students SET course = ? WHERE id = ?";
	        	PreparedStatement ps = conn.prepareStatement(sql);
	        	ps.setString(1, "ECE");
	        	ps.setInt(2, 1);
	        	ps.setString(1, "ECE");
	        	int rowsUpdated = ps.executeUpdate();
	        	if(rowsUpdated > 0) {
	        		System.out.println("Student record updated successfully!");
	        	}
	        	else {
	        		System.out.println("No student record found with the given id.");
	        	}
	        	}
	        catch(Exception e) {
	        	e.printStackTrace();
	        }
	}

}
