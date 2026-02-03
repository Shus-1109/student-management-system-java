//package dao;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.Statement;
//
//import model.Student;
//import util.DBConnection;
//
//public class StudentDAO {
//
//    // INSERT STUDENT
//    public void addStudent(Student s) {
//        String sql = "INSERT INTO students(name, reg_no, branch) VALUES (?, ?, ?)";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, s.getName());
//            ps.setInt(2, s.getRegNo());
//            ps.setString(3, s.getBranch());
//
//            ps.executeUpdate();
//            System.out.println("Student added successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    // VIEW ALL STUDENTS
//    public void viewStudents() {
//        String sql = "SELECT * FROM students";
//
//        try (Connection con = DBConnection.getConnection();
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql)) {
//
//            System.out.println("ID\tName\tRegNo\tBranch");
//
//            while (rs.next()) {
//                System.out.println(
//                        rs.getInt("id") + "\t" +
//                        rs.getString("name") + "\t" +
//                        rs.getInt("reg_no") + "\t" +
//                        rs.getString("branch")
//                );
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    // UPDATE STUDENT BRANCH
//    public void updateStudent(int regNo, String newBranch) {
//        String sql = "UPDATE students SET branch = ? WHERE reg_no = ?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, newBranch);
//            ps.setInt(2, regNo);
//
//            ps.executeUpdate();
//            System.out.println("Student updated successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    // DELETE STUDENT
//    public void deleteStudent(int regNo) {
//        String sql = "DELETE FROM students WHERE reg_no = ?";
//
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, regNo);
//            ps.executeUpdate();
//
//            System.out.println("Student deleted successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}

package dao;

import java.sql.*;

import model.Student;
import util.DBConnection;

public class StudentDAO {

    // ===============================
    // INSERT STUDENT
    // ===============================
    public void addStudent(Student s) {

        String sql = "INSERT INTO students(name, reg_no, branch) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getRegNo());
            ps.setString(3, s.getBranch());

            ps.executeUpdate();
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ===============================
    // LIST ALL STUDENTS (your viewStudents)
    // ===============================
    public void listAllStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Name\tRegNo\tBranch");

            while (rs.next()) {
                System.out.println(
                        rs.getString("name") + "\t" +
                        rs.getInt("reg_no") + "\t" +
                        rs.getString("branch")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ===============================
    // SEARCH STUDENT (NEW)
    // ===============================
    public void searchStudent(int regNo) {

        String sql = "SELECT * FROM students WHERE reg_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, regNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        rs.getString("name") + " | " +
                        rs.getInt("reg_no") + " | " +
                        rs.getString("branch")
                );
            } else {
                System.out.println("Student not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ===============================
    // UPDATE STUDENT BRANCH
    // ===============================
    public void updateStudent(int regNo, String newBranch) {

        String sql = "UPDATE students SET branch = ? WHERE reg_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newBranch);
            ps.setInt(2, regNo);

            ps.executeUpdate();
            System.out.println("Student updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ===============================
    // DELETE STUDENT
    // ===============================
    public void deleteStudent(int regNo) {

        String sql = "DELETE FROM students WHERE reg_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, regNo);
            ps.executeUpdate();

            System.out.println("Student deleted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void searchByName(String name) {

        String sql = "SELECT * FROM students WHERE name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("name") + " | " +
                        rs.getInt("reg_no") + " | " +
                        rs.getString("branch")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

