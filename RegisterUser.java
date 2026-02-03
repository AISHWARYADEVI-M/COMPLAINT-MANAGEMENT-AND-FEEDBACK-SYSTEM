package servlets;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterUser {

    public static void register(String name, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, "USER");
            ps.executeUpdate();
            System.out.println("User registered successfully!");
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
