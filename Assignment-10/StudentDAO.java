package networkassignment.pkg10;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public boolean add(Student student)
            throws SQLException {

        String sql = "INSERT INTO students "
                + "(name, email, department) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.name);
            ps.setString(2, student.email);
            ps.setString(3, student.department);

            return ps.executeUpdate() > 0;
        }
    }

    // FIND STUDENT
    public Student find(int id)
            throws SQLException {

        String sql = "SELECT id, name, email, department "
                + "FROM students WHERE id = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("department"));
                }
            }
        }

        return null;
    }

    // LIST ALL STUDENTS
    public List<Student> findAll()
            throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT id, name, email, department "
                + "FROM students ORDER BY id";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department")));
            }
        }

        return students;
    }

    // UPDATE STUDENT
    public boolean update(Student student)
            throws SQLException {

        String sql = "UPDATE students SET "
                + "name = ?, email = ?, department = ? "
                + "WHERE id = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.name);
            ps.setString(2, student.email);
            ps.setString(3, student.department);
            ps.setInt(4, student.id);

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE STUDENT
    public boolean delete(int id)
            throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DatabaseConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}