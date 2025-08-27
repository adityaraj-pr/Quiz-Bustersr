package quiz.application;

import java.sql.*;

public class Database {
    
    public static void saveScore(String username, int score) {
        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/quizapp","root", "asdf123" 
            );

            // Insert score into table
            String query = "INSERT INTO scores (username, score) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setInt(2, score);

            ps.executeUpdate();

            System.out.println("Score inserted successfully!");

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void main(String[] args) {
        String testUsername = "Aditya";
        int testScore = 9;
        saveScore(testUsername, testScore);
    }
} 