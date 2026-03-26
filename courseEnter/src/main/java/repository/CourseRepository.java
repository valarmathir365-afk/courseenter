package repository;

import util.DBConnection;
import java.sql.*;

public class CourseRepository {

    public void addCourse(String name, int seats) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO course(name, max_seats) VALUES(?,?)");

            ps.setString(1, name);
            ps.setInt(2, seats);

            ps.executeUpdate();
            System.out.println("Course Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCourses() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM course");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " Seats:" +
                        rs.getInt("max_seats"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCourse(int id, String name, int seats) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE course SET name=?, max_seats=? WHERE id=?");

            ps.setString(1, name);
            ps.setInt(2, seats);
            ps.setInt(3, id);

            System.out.println(ps.executeUpdate() > 0 ? "Updated" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM course WHERE id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}