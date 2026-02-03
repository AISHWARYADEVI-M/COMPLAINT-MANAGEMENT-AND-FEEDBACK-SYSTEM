package servlets;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Feedback {

    // Submit feedback
    public static void submitFeedback(int userId, String message) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO feedback (user_id, message) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setString(2, message);
            ps.executeUpdate();
            ps.close();
            System.out.println("✅ Feedback submitted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Admin view all feedback
    public static void viewAllFeedback() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT f.feedback_id, u.name, f.message, f.submitted_at " +
                    "FROM feedback f JOIN users u ON f.user_id = u.user_id";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("-----------------------------------------------------------");
            System.out.printf("| %-5s | %-15s | %-30s | %-20s |\n",
                    "ID", "User", "Message", "Submitted At");
            System.out.println("-----------------------------------------------------------");

            boolean hasData = false;
            while(rs.next()) {
                hasData = true;
                System.out.printf("| %-5d | %-15s | %-30s | %-20s |\n",
                        rs.getInt("feedback_id"),
                        rs.getString("name"),
                        rs.getString("message"),
                        rs.getTimestamp("submitted_at"));

            }
            if(!hasData) System.out.println("No feedback found.");
            System.out.println("-----------------------------------------------------------");

            rs.close();
            ps.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
