package servlets;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginUser {

    public static String login(String email, String password) {
        String role = null;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT role FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                role = rs.getString("role"); // USER or ADMIN
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return role; // returns null if login fails
    }
}
