import java.sql.SQLException;

public interface TodoService {

    void addTask(String task) throws SQLException;

    void viewTasks() throws SQLException;

    void markTaskCompleted(int id) throws SQLException;

    void deleteTask(int id) throws SQLException;
}