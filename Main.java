import servlets.*;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static int loggedInUserId = -1;
    private static String loggedInUserRole = null;

    public static void main(String[] args) {
        System.out.println("===== Welcome to Complaint Management System =====");

        while (true) {
            if (loggedInUserRole == null) showGuestMenu();
            else if (loggedInUserRole.equals("USER")) showUserMenu();
            else if (loggedInUserRole.equals("ADMIN")) showAdminMenu();
        }
    }

    // ================== Guest Menu ==================
    private static void showGuestMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
        int choice = sc.nextInt(); sc.nextLine(); // consume newline

        switch(choice){
            case 1 -> registerUser();
            case 2 -> loginUser();
            case 3 -> exitApp();
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ================== User Menu ==================
    private static void showUserMenu() {
        System.out.println("\n=== User Menu ===");
        System.out.println("1. Submit Complaint");
        System.out.println("2. Submit Feedback");
        System.out.println("3. Logout");
        System.out.print("Choose: ");
        int choice = sc.nextInt(); sc.nextLine(); // consume newline

        switch(choice){
            case 1 -> submitComplaint();
            case 2 -> submitFeedback();
            case 3 -> logout();
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ================== Admin Menu ==================
    private static void showAdminMenu() {
        System.out.println("\n=== Admin Menu ===");
        System.out.println("1. View All Complaints");
        System.out.println("2. Update Complaint Status");
        System.out.println("3. View All Feedback");
        System.out.println("4. Logout");
        System.out.print("Choose: ");
        int choice = sc.nextInt(); sc.nextLine(); // consume newline

        switch(choice){
            case 1 -> {
                AdminDashboard.viewAllComplaints();
                System.out.println("\nPress ENTER to return...");
                sc.nextLine();
            }
            case 2 -> {
                updateComplaintStatus();
                System.out.println("\nPress ENTER to return...");
                sc.nextLine();
            }
            case 3 -> {
                Feedback.viewAllFeedback();
                System.out.println("\nPress ENTER to return...");
                sc.nextLine();
            }
            case 4 -> logout();
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ================== Guest Methods ==================
    private static void registerUser() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        RegisterUser.register(name, email, pass);
    }

    private static void loginUser() {
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        String role = LoginUser.login(email, pass);

        if (role == null) {
            System.out.println("❌ Login failed!");
        } else {
            loggedInUserRole = role;
            loggedInUserId = fetchUserIdByEmail(email);
            System.out.println("✅ Login successful as " + role + "!");
        }
    }

    // ================== User Methods ==================
    private static void submitComplaint() {
        System.out.print("Title: "); String title = sc.nextLine();
        System.out.print("Category: "); String category = sc.nextLine();
        System.out.print("Description: "); String desc = sc.nextLine();
        SubmitComplaint.submit(loggedInUserId, title, category, desc);
    }

    private static void submitFeedback() {
        System.out.print("Enter your feedback: ");
        String message = sc.nextLine();
        Feedback.submitFeedback(loggedInUserId, message);
    }

    // ================== Admin Methods ==================
    private static void updateComplaintStatus() {
        System.out.print("Enter Complaint ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter new status: "); String status = sc.nextLine();
        AdminDashboard.updateStatus(id, status);
    }

    // ================== Helper Methods ==================
    private static void logout() {
        loggedInUserRole = null;
        loggedInUserId = -1;
        System.out.println("✅ Logged out successfully!");
    }

    private static void exitApp() {
        System.out.println("Exiting... Goodbye!");
        System.exit(0);
    }

    private static int fetchUserIdByEmail(String email) {
        int id = -1;
        try {
            var con = util.DBConnection.getConnection();
            var ps = con.prepareStatement("SELECT user_id FROM users WHERE email=?");
            ps.setString(1, email);
            var rs = ps.executeQuery();
            if (rs.next()) id = rs.getInt("user_id");
            rs.close(); ps.close(); con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return id;
    }
}
