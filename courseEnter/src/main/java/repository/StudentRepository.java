package repository;

import util.DBConnection;
import entity.Student;
import java.sql.*;

public class StudentRepository {

    // 🔥 FEATURE: Seat Check before Insert
    public void registerStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            // count current students
            PreparedStatement countPs = con.prepareStatement(
                    "SELECT COUNT(*) FROM student WHERE course_id=?");
            countPs.setInt(1, s.getCourseId());
            ResultSet rs = countPs.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            // get max seats
            PreparedStatement seatPs = con.prepareStatement(
                    "SELECT max_seats FROM course WHERE id=?");
            seatPs.setInt(1, s.getCourseId());
            ResultSet rs2 = seatPs.executeQuery();

            if (rs2.next()) {
                int maxSeats = rs2.getInt(1);

                if (count >= maxSeats) {
                    System.out.println("Course Full!");
                    return;
                }
            }

            // insert student
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(name, course_id) VALUES(?,?)");

            ps.setString(1, s.getName());
            ps.setInt(2, s.getCourseId());

            ps.executeUpdate();
            System.out.println("Student Registered");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " CourseID:" +
                        rs.getInt("course_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET name=?, course_id=? WHERE id=?");

            ps.setString(1, s.getName());
            ps.setInt(2, s.getCourseId());
            ps.setInt(3, s.getId());

            System.out.println(ps.executeUpdate() > 0 ? "Updated" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM student WHERE id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}