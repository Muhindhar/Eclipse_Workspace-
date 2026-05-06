package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CreateTable {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "root123";

        try (Connection conn = DriverManager.getConnection(dburl, username, password)) {

            String sql = "CREATE TABLE Students (" +
                    "id INT NOT NULL, " +
                    "name VARCHAR(255), " +
                    "course VARCHAR(255), " +
                    "email VARCHAR(255), " +
                    "PRIMARY KEY (id))";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.executeUpdate();

            System.out.println("Table created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
}