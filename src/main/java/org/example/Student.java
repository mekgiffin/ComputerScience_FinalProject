package org.example;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 0;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * register for a course
     * @param course the course being registered for
     * @return if it worked or not
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * drop a course and remove the student from every assignments and the course
     * @param course the course being dropped
     * @return if the course was dropped
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);

        int indexOfCurrentStudent = course.getRegisteredStudents().indexOf(this);
        course.getRegisteredStudents().remove(indexOfCurrentStudent);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(indexOfCurrentStudent);
        }
        return true;
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.studentId = String.format("S%06d", nextId++);
        this.registeredCourses = new ArrayList<>();
    }

    public String toSimplifiedString() {
        return String.format("%s, %s, %s", studentId, studentName, department.getDepartmentName());
    }

    @Override
    public String toString() {
        String infoString = String.format("%s, %s, %s, %s, %s", studentId, studentName, gender, address, department);
        for (Course cour : registeredCourses) {
            String courseInfo = String.format(", %s, %s, %s", cour.getCourseId(), cour.getCourseName(), cour.getDepartment().getDepartmentName());
            infoString = infoString + courseInfo;
        }
        return infoString;
    }
}
