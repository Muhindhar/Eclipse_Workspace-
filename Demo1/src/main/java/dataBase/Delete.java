package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String dburl = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "root123";
        try(Connection conn = DriverManager.getConnection(dburl, username, password)){
			String sql = "DELETE FROM Students WHERE id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, 1);
			int rowsDeleted = ps.executeUpdate();
			if(rowsDeleted > 0) {
				System.out.println("Student record deleted successfully!");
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
