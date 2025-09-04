import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students(name, rollno, course, marks) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getRollno());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getMarks());
            int n = ps.executeUpdate();
            return n > 0;
        } catch (Exception e) {
            System.out.println("Error in addStudent: " + e.getMessage());
            return false;
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getString("rollno"), rs.getString("course"), rs.getInt("marks"));
                list.add(s);
            }
        } catch (Exception e) {
            System.out.println("Error in getAllStudents: " + e.getMessage());
        }
        return list;
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getString("rollno"), rs.getString("course"), rs.getInt("marks"));
            }
        } catch (Exception e) {
            System.out.println("Error in getStudentById: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET name = ?, rollno = ?, course = ?, marks = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getRollno());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getMarks());
            ps.setInt(5, s.getId());
            int n = ps.executeUpdate();
            return n > 0;
        } catch (Exception e) {
            System.out.println("Error in updateStudent: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int n = ps.executeUpdate();
            return n > 0;
        } catch (Exception e) {
            System.out.println("Error in deleteStudent: " + e.getMessage());
            return false;
        }
    }
}
