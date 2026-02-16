import java.sql.*;
import java.util.ArrayList;

public class TaskDAO {
    
    private static final String URL = "jdbc:sqlite:taskpulse.db";
    
    public TaskDAO() {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite Driver not found: " + e.getMessage());
        }
    }
    
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS tasks (" +
                "id INTEGER PRIMARY KEY, " +
                "title TEXT NOT NULL, " +
                "description TEXT, " +
                "priority TEXT, " +
                "due_date TEXT, " +
                "is_completed INTEGER DEFAULT 0)";
        
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
        }
    }
    
    public void saveTask(Task task) {
        String sql = "INSERT INTO tasks(id, title, description, priority, due_date, is_completed) VALUES(?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, task.getId());
            pstmt.setString(2, task.getTitle());
            pstmt.setString(3, task.getDescription());
            pstmt.setString(4, task.getPriority());
            pstmt.setString(5, task.getDueDate());
            pstmt.setInt(6, task.isCompleted() ? 1 : 0);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB Save Error: " + e.getMessage());
        }
    }
    
    public void updateTask(Task task) {
        String sql = "UPDATE tasks SET title = ?, description = ?, priority = ?, due_date = ?, is_completed = ? WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getPriority());
            pstmt.setString(4, task.getDueDate());
            pstmt.setInt(5, task.isCompleted() ? 1 : 0);
            pstmt.setInt(6, task.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB Update Error: " + e.getMessage());
        }
    }
    
    public void deleteTaskById(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB Delete Error: " + e.getMessage());
        }
    }
    
    public ArrayList<Task> loadAllTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks ORDER BY CASE priority WHEN 'High' THEN 1 WHEN 'Medium' THEN 2 ELSE 3 END, due_date ASC";
        
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Task task = new Task(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("priority"),
                    rs.getString("due_date")
                );
                task.setCompleted(rs.getInt("is_completed") == 1);
                tasks.add(task);
            }
        } catch (SQLException e) {
            System.out.println("DB Load Error: " + e.getMessage());
        }
        
        return tasks;
    }
    
    public int getMaxId() {
        String sql = "SELECT MAX(id) FROM tasks";
        int maxId = 0;
        
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                maxId = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("DB MaxId Error: " + e.getMessage());
        }
        
        return maxId;
    }
}
