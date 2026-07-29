

package com.example.gradebook_restapi;
import java.sql.Statement;

import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Service
public class RegistrationService {
    private static final String DB_URL = "jdbc:sqlite:school.db";
    public RegistrationService() {


        setUpDatabase(); // Create tables if they don't exist

        /* 

        // Create three Course objects
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH201", "Calculus I", 4);
        Course course3 = new Course("HIST301", "World History", 3);


        // Create two Student objects
        Student student1 = new Student("John", "Doe", "STU123");
        Student student2 = new Student("Jane", "Smith", "STU456");
        
        
        // Insert students into the database
        insertStudentIntoDatabase(student1);
        insertStudentIntoDatabase(student2);
        // Insert courses into the database
        insertCourseIntoDatabase(course1);
        insertCourseIntoDatabase(course2);
        insertCourseIntoDatabase(course3);
        // Enroll students in courses
        insertEnrollmentIntoDatabase(student2, findCourseByCode("CS101"), 0);
        insertEnrollmentIntoDatabase(student1, findCourseByCode("CS101"), 0);
        insertEnrollmentIntoDatabase(student1, findCourseByCode("HIST301"), 0);
        insertEnrollmentIntoDatabase(student2, findCourseByCode("MATH201"), 0);
        //assign grades to students
        updateEnrollmentGradeInDatabase(student2, findCourseByCode("CS101"), 4.0);
        updateEnrollmentGradeInDatabase(student1, findCourseByCode("CS101"), 3.0);
        updateEnrollmentGradeInDatabase(student1, findCourseByCode("HIST301"), 4.0);
        updateEnrollmentGradeInDatabase(student2, findCourseByCode("MATH201"), 3.5);

        //calculate GPA for each student
        double gpa1 = calculateGPA(student1);
        double gpa2 = calculateGPA(student2);
        System.out.println("GPA of " + student1.getFirstName() + " " + student1.getLastName() + ": " + gpa1);
        System.out.println("GPA of " + student2.getFirstName() + " "+ student2.getLastName() + ": " + gpa2);
*/

    }
    // Method to set up the database and create tables if they don't exist
    private static void setUpDatabase() {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON");
            stmt.execute("CREATE TABLE IF NOT EXISTS students (studentId TEXT PRIMARY KEY, firstName TEXT, lastName TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS courses (courseCode TEXT PRIMARY KEY, title TEXT, creditHours INTEGER)");
            stmt.execute("CREATE TABLE IF NOT EXISTS enrollments (studentId TEXT, courseCode TEXT, grade REAL, PRIMARY KEY(studentId, courseCode))");

            // stmt.execute("CREATE TABLE IF NOT EXISTS enrollments (studentId TEXT, courseCode TEXT, grade REAL, PRIMARY KEY(studentId, courseCode) REFERENCES students(studentId) ON DELETE CASCADE REFERENCES courses(courseCode) ON DELETE CASCADE)");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    // Method to insert a student into the database
    public  void insertStudentIntoDatabase(Student student) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("INSERT INTO students (studentId, firstName, lastName) VALUES ('%s', '%s', '%s')",
                    student.getStudentId(), student.getFirstName(), student.getLastName());
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    // Method to insert a course into the database
    public void insertCourseIntoDatabase(Course course) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("INSERT INTO courses (courseCode, title, creditHours)VALUES ('%s', '%s', %d)", course.getCourseCode(), course.getTitle(), course.getCreditHours());
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    // Method to insert an enrollment into the database
    public void insertEnrollmentIntoDatabase(Student student, Course course, double grade) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("INSERT INTO enrollments (studentId, courseCode, grade) VALUES ('%s', '%s', %f)",
                    student.getStudentId(), course.getCourseCode(), grade);
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    // Method to update the grade of an enrollment in the database
    public void assignGrade(Student student, Course course, double grade) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("UPDATE enrollments SET grade = %f WHERE studentId = '%s' AND courseCode = '%s'",
                    grade, student.getStudentId(), course.getCourseCode());
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Student findStudentById(String studentId) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("SELECT * FROM students WHERE studentId = '%s'", studentId);
            var rs = stmt.executeQuery(sql);
            if(rs.next()) {
                System.out.println("Student found: " + rs.getString("firstName") + " " + rs.getString("lastName"));
                return new Student(rs.getString("firstName"), rs.getString("lastName"), rs.getString("studentId"));
            } else {
                System.out.println("Student not found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    // Method to find a course by its course code
    public Course findCourseByCode(String courseCode) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("SELECT * FROM courses WHERE courseCode = '%s'", courseCode);
            var rs = stmt.executeQuery(sql);
            if(rs.next()) {
                System.out.println("Course found: " + rs.getString("title") + ", Credit Hours: " + rs.getInt("creditHours"));
                return new Course(rs.getString("courseCode"), rs.getString("title"), rs.getInt("creditHours"));
            } else {
                System.out.println("Course not found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public int totalCreditHours(Student student) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("SELECT SUM(c.creditHours) AS totalCreditHours FROM enrollments e JOIN courses c ON e.courseCode = c.courseCode WHERE e.studentId = '%s'", student.getStudentId());
            var rs = stmt.executeQuery(sql);
            if(rs.next()) {
                return rs.getInt("totalCreditHours");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    public int totalCreditHoursv2(Student student) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("SELECT courseCode FROM enrollments WHERE studentId = '%s'", student.getStudentId());
            var rs = stmt.executeQuery(sql);
            int creditHours = 0;
            if(rs.next()) {
                String courseCode = rs.getString("courseCode");
                String sql2 = String.format("SELECT creditHours FROM courses WHERE courseCode = '%s'", courseCode);
                var rs2 = stmt.executeQuery(sql2);
                if(rs2.next()) {
                    creditHours += rs2.getInt("creditHours");
                }
            } else {    
                return creditHours;
            }
            return creditHours;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    // Method to calculate the GPA of a student
    public double calculateGPA(Student student) {
        try(Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            String sql = String.format("SELECT e.grade, c.creditHours FROM enrollments e JOIN courses c ON e.courseCode = c.courseCode WHERE e.studentId = '%s'", student.getStudentId());
            var rs = stmt.executeQuery(sql);
            double totalPoints = 0.0;
            int totalCreditHours = 0;
            while(rs.next()) {
                double grade = rs.getDouble("grade");
                int creditHours = rs.getInt("creditHours");
                totalPoints += grade * creditHours;
                totalCreditHours += creditHours;
            }
            double gpa = (totalCreditHours > 0) ? (totalPoints / totalCreditHours) : 0.0;
            System.out.println("GPA of " + student.getFirstName() + " " + student.getLastName() + ": " + gpa);
            return gpa;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0.0;
    }
    


}
