import java.sql.*;

public class TodoServiceImpl implements TodoService {

    private static final String URL = "jdbc:mysql://localhost:3306/tododb";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public void addTask(String task) throws SQLException {
        String query = "INSERT INTO todo (task) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, task);
            ps.executeUpdate();
            System.out.println("Task added successfully!");
        }
    }

    @Override
    public void viewTasks() throws SQLException {
        String query = "SELECT * FROM todo";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n---- TODO LIST ----");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("task") + " | " +
                        rs.getString("status")
                );
            }
        }
    }

    @Override
    public void markTaskCompleted(int id) throws SQLException {
        String query = "UPDATE todo SET status = 'COMPLETED' WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Task marked as completed!");
            else
                System.out.println("Task not found!");
        }
    }

    @Override
    public void deleteTask(int id) throws SQLException {
        String query = "DELETE FROM todo WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Task deleted!");
            else
                System.out.println("Task not found!");
        }
    }
}