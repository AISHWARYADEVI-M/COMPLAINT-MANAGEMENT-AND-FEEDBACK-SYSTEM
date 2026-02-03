package servlets;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDashboard {

    public static void viewAllComplaints() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT c.complaint_id, u.name, c.title, c.category, c.description, c.status " +
                    "FROM complaints c JOIN users u ON c.user_id = u.user_id";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("-------------------------------------------------------------------------------------------------");
            System.out.printf("| %-5s | %-15s | %-20s | %-15s | %-20s | %-10s |\n",
                    "ID", "User", "Title", "Category", "Description", "Status");
            System.out.println("-------------------------------------------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("| %-5d | %-15s | %-20s | %-15s | %-20s | %-10s |\n",
                        rs.getInt("complaint_id"),
                        rs.getString("name"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("description"),
                        rs.getString("status"));
            }

            if(!hasData){
                System.out.println("No complaints found.");
            }

            System.out.println("-------------------------------------------------------------------------------------------------");
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStatus(int complaintId, String status) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE complaints SET status=? WHERE complaint_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, complaintId);
            int updated = ps.executeUpdate();
            if(updated > 0){
                System.out.println("✅ Complaint status updated successfully!");
            } else {
                System.out.println("❌ Complaint ID not found!");
            }
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
