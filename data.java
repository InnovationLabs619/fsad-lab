import java.sql.*;

public class UniversityDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/universitydb1";
        String user = "";         
        String password = "1234"; 

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
           
            conn = DriverManager.getConnection(url, user, password);

          
            int studentId = 999; // Example: missing student
            String query = "SELECT s.student_id, s.student_name, s.age, d.dept_name " +
                           "FROM Student s JOIN Department d ON s.dept_id = d.dept_id " +
                           "WHERE s.student_id = ?";
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, studentId);

            rs = stmt.executeQuery();

            // Step 3: Handle missing student data
            if (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("dept_name"));
            } else {
                throw new StudentNotFoundException("Student with ID " + studentId + " not found!");
            }

        } catch (StudentNotFoundException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        } finally {
            // Step 4: Close resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }
}

// Custom Exception Class
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
