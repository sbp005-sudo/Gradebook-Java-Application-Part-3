
package com.example.gradebook_restapi;
import java.util.Objects;

public class Student {
    private String firstName;
    private String lastName;
    private String studentId; // unique, format like STU101
    
    // Constructor to initialize a Student object
    public Student(String firstName, String lastName, String studentId) {
        setFirstName(firstName);
        setLastName(lastName);
        setStudentId(studentId);
    }




    // Getters and setters for the Student class
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("firstName cannot be null or empty");
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("lastName cannot be null or empty");
        }
        this.lastName = lastName.trim();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || !studentId.matches("STU\\d+")) {
            throw new IllegalArgumentException("studentId must match pattern STU###");
        }
        this.studentId = studentId;
    }
    // Override the toString method to provide a string representation of the Student object
    @Override
    public String toString() {
        return String.format("Student[%s: %s %s]", studentId, firstName, lastName);
    }
    // Override the equals and hashCode methods for proper comparison and hashing
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student other = (Student) o;
        return Objects.equals(studentId, other.studentId);
    }
    // Override the hashCode method to ensure that equal objects have the same hash code
    @Override
    public int hashCode() {
        return Objects.hashCode(studentId);
    }

}
