package com.sms.dao;
import com.sms.model.*;
import com.sms.util.*;
import java.sql.*;
import java.util.*;

public class StudentDao{
public void addStudent(Student student) {
    String query = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, student.getName());
        ps.setInt(2, student.getAge());
        ps.setString(3, student.getCourse());
        ps.executeUpdate();

        System.out.println("Student Added Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

// READ (using Collection)
public List<Student> getAllStudents() {
    List<Student> list = new ArrayList<>();
    String query = "SELECT * FROM students";

    try (Connection con = DBConnection.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(query)) {

        while (rs.next()) {
            Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("course")
            );
            list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

// UPDATE
public void updateStudent(Student student) {
    String query = "UPDATE students SET name=?, age=?, course=? WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, student.getName());
        ps.setInt(2, student.getAge());
        ps.setString(3, student.getCourse());
        ps.setInt(4, student.getId());
        ps.executeUpdate();

        System.out.println("Student Updated Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

// DELETE
public void deleteStudent(int id) {
    String query = "DELETE FROM students WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Student Deleted Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
