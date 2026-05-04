package university;

import java.sql.*;
import java.util.*;

public class TeacherDAO {

    public void addTeacher(Teacher t) {
        String sql = "INSERT INTO teachers VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getId());
            ps.setString(2, t.getName());
            ps.setString(3, t.getSubject());

            ps.executeUpdate();
            System.out.println("Teacher added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Teacher> getAllTeachers() {
        List<Teacher> list = new ArrayList<>();
        String sql = "SELECT * FROM teachers";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Teacher(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("subject")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateTeacher(Teacher t) {
        String sql = "UPDATE teachers SET name=?, subject=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.setString(2, t.getSubject());
            ps.setInt(3, t.getId());

            ps.executeUpdate();
            System.out.println("Teacher updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteTeacher(int id) {
        String sql = "DELETE FROM teachers WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Teacher deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}