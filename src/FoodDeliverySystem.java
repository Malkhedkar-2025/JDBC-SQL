import java.sql.*;

public class FoodDeliverySystem {

    // UPDATE THESE with your local database credentials
    static final String DB_URL = "jdbc:mysql://localhost:3306/FOOD_DELIVERY_SYSTEM";
    static final String USER = "root";
    static final String PASS = "admin";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            System.out.println("--- Connected to Database ---");

            setupDatabase(conn);      // Step 1: Create Tables
            seedData(conn);           // Step 2: Insert Sample Data
            
            // Step 3: Execute all requested Tasks
            runTask(conn, "Task 1: All Food Items", 
                    "SELECT * FROM Food_Items");

            runTask(conn, "Task 2: Food Items > ₹200", 
                    "SELECT * FROM Food_Items WHERE price > 200");

            runTask(conn, "Task 3a: Price > 150 AND Restaurant 2", 
                    "SELECT * FROM Food_Items WHERE price > 150 AND restaurant_id = 2");

            runTask(conn, "Task 3b: Restaurants in Chennai OR Bangalore", 
                    "SELECT * FROM Restaurants WHERE city = 'Chennai' OR city = 'Bangalore'");

            runTask(conn, "Task 4a: Customers starting with 'A'", 
                    "SELECT * FROM Customers WHERE name LIKE 'A%'");

            runTask(conn, "Task 4b: Food containing 'Pizza'", 
                    "SELECT * FROM Food_Items WHERE food_name LIKE '%Pizza%'");

            runTask(conn, "Task 5: Price between 100 and 300", 
                    "SELECT * FROM Food_Items WHERE price BETWEEN 100 AND 300");

            runTask(conn, "Task 6: Sorted by Price (High to Low)", 
                    "SELECT * FROM Food_Items ORDER BY price DESC");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void setupDatabase(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        // Drop existing tables to start fresh (Reverse order of Foreign Keys)
        stmt.executeUpdate("DROP TABLE IF EXISTS Orders");
        stmt.executeUpdate("DROP TABLE IF EXISTS Food_Items");
        stmt.executeUpdate("DROP TABLE IF EXISTS Restaurants");
        stmt.executeUpdate("DROP TABLE IF EXISTS Customers");

        // Create Tables
        stmt.executeUpdate("CREATE TABLE Customers (customer_id INT PRIMARY KEY, name VARCHAR(50), city VARCHAR(50), phone VARCHAR(15))");
        stmt.executeUpdate("CREATE TABLE Restaurants (restaurant_id INT PRIMARY KEY, restaurant_name VARCHAR(50), city VARCHAR(50), rating DECIMAL(2,1))");
        stmt.executeUpdate("CREATE TABLE Food_Items (food_id INT PRIMARY KEY, food_name VARCHAR(50), price DECIMAL(10,2), restaurant_id INT, FOREIGN KEY (restaurant_id) REFERENCES Restaurants(restaurant_id))");
        stmt.executeUpdate("CREATE TABLE Orders (order_id INT PRIMARY KEY, customer_id INT, food_id INT, quantity INT, order_date DATE, FOREIGN KEY (customer_id) REFERENCES Customers(customer_id), FOREIGN KEY (food_id) REFERENCES Food_Items(food_id))");
        System.out.println("Tables created successfully.");
    }

    private static void seedData(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        // Insert Sample Data
        stmt.executeUpdate("INSERT INTO Customers VALUES (1, 'Amit', 'Chennai', '9876543210'), (2, 'Anjali', 'Bangalore', '9123456789'), (3, 'Rahul', 'Mumbai', '9988776655')");
        stmt.executeUpdate("INSERT INTO Restaurants VALUES (1, 'Pizza Hut', 'Chennai', 4.2), (2, 'Burger King', 'Bangalore', 4.0), (3, 'Spice Garden', 'Chennai', 4.5)");
        stmt.executeUpdate("INSERT INTO Food_Items VALUES (101, 'Cheese Pizza', 250.00, 1), (102, 'Veggie Pizza', 180.00, 1), (103, 'Whopper Burger', 160.00, 2), (104, 'French Fries', 90.00, 2), (105, 'Paneer Tikka', 320.00, 3)");
        stmt.executeUpdate("INSERT INTO Orders VALUES (501, 1, 101, 1, '2023-10-01'), (502, 2, 103, 2, '2023-10-02')");
        System.out.println("Sample data inserted.");
    }

    private static void runTask(Connection conn, String title, String sql) throws SQLException {
        System.out.println("\n--- " + title + " ---");
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            ResultSetMetaData meta = rs.getMetaData();
            int cols = meta.getColumnCount();
            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    System.out.print(meta.getColumnName(i) + ": " + rs.getString(i) + (i < cols ? " | " : ""));
                }
                System.out.println();
            }
        }
    }
}