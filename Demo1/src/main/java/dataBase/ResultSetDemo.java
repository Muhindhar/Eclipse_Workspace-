package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultSetDemo {

    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "root123";

        String sql = "SELECT * FROM Students";

        try (Connection conn = DriverManager.getConnection(dburl, username, password);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int count = 0;

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String email = rs.getString("email");

                System.out.println("Student " + (++count) + 
                        ": " + id + " " + name + " " + course + " " + email);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}