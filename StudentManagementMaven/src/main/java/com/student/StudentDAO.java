package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // Add Student
    public void addStudent(Student student) {

        String sql = "INSERT INTO student(id,name,age,course) VALUES(?,?,?,?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Added Successfully.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    public void viewStudents() {

        String sql = "SELECT * FROM student";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----------------------------------------------");
            System.out.printf("%-5s %-15s %-5s %-15s%n", "ID", "NAME", "AGE", "COURSE");
            System.out.println("----------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-15s %-5d %-15s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Update Student
    public void updateStudent(int id, String course) {

        String sql = "UPDATE student SET course=? WHERE id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("\nStudent Updated Successfully.");
            else
                System.out.println("\nStudent ID Not Found.");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Student
    public void deleteStudent(int id) {

        String sql = "DELETE FROM student WHERE id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("\nStudent Deleted Successfully.");
            else
                System.out.println("\nStudent ID Not Found.");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}