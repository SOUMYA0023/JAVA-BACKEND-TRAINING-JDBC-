import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sql_training";
        String user = System.getProperty("db.user", "root");
        String password = System.getProperty("db.password", "");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load JDBC Driver
            Connection conn = DriverManager.getConnection(url, user, password); // Establish connection

            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Order_Full_Data_1NF WHERE Order_Number = ?");
            stmt.setInt(1, 10102); // Set the Order_Number parameter

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("Order_Number: " + rs.getInt("Order_Number") + ", Customer_Name: " + rs.getString("Customer_Name"));
            }

            System.out.println("Database connected successfully as user: " + user + "!");
            conn.close(); // Close the connection
        } catch (Exception e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
            System.err.println("Please check the following:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'sql_training' exists");
            System.err.println("3. Username and password are correct");
            System.err.println("4. Table 'Order_Full_Data_1NF' exists in the database");
            e.printStackTrace();
        }
    }
}