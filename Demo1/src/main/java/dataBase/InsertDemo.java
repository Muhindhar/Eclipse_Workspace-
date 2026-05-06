package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDemo {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "root123";

        String sql = "INSERT INTO Students (id, name, course, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dburl, username, password);
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, 1);
            statement.setString(2, "John Doe");
            statement.setString(3, "Computer Science");
            statement.setString(4, "john@example.com");

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("A new student was inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}