package servlets;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SubmitComplaint {

    public static void submit(int userId, String title, String category, String description) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO complaints (user_id, title, category, description, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setString(2, title);
            ps.setString(3, category);
            ps.setString(4, description);
            ps.setString(5, "Pending");
            ps.executeUpdate();
            System.out.println("Complaint submitted successfully!");
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
