
package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Display all students
    public void displayStudents() {

        String sql = """
                SELECT s.student_id, s.name, s.email,
                       s.age, s.marks, d.dept_name
                FROM students s
                JOIN departments d
                ON s.dept_id = d.dept_id
                """;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- STUDENT DETAILS ---");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("student_id")
                                + " | Name: " + rs.getString("name")
                                + " | Email: " + rs.getString("email")
                                + " | Age: " + rs.getInt("age")
                                + " | Marks: " + rs.getDouble("marks")
                                + " | Department: " + rs.getString("dept_name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Add a new student
    public void addStudent(String name, String email,
            int age, double marks, int deptId) {

        String sql = "INSERT INTO students "
                + "(name, email, age, marks, dept_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setDouble(4, marks);
            ps.setInt(5, deptId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to add student.");
            e.printStackTrace();
        }
    }

    // Update student marks
    public void updateMarks(int studentId, double newMarks) {

        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student marks updated successfully!");
            } else {
                System.out.println("Student ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete a student
    public void deleteStudent(int studentId) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search student by ID
    public void searchStudentById(int studentId) {

        String sql = """
                SELECT s.student_id, s.name, s.email,
                       s.age, s.marks, d.dept_name
                FROM students s
                JOIN departments d
                ON s.dept_id = d.dept_id
                WHERE s.student_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n--- STUDENT FOUND ---");
                    System.out.println("ID: " + rs.getInt("student_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Marks: " + rs.getDouble("marks"));
                    System.out.println("Department: " + rs.getString("dept_name"));

                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
