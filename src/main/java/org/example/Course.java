package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credit;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private static int nextId = 1;


    public Course(String courseName, double credit, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credit = credit;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * registers a student to the course
     * @param student the student being registered
     * @return true
     */
    public boolean registerStudent(Student student) {
        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        return true;
    }

    /**
     * checks if the weight is valid for all the assignments
     * @return a boolean on if the weight is valid or not
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return sum == 100;
    }

    /**
     * calculate the average of every student for an assignment
     * @return the average on said assignment
     */
    public int[] calcStudentsAverage() {
        double sum = 0;
        int[] studentsAverages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            sum = 0;
            for (Assignment assignment : assignments) {
                if (assignment.getScores().get(i) != null) {
                    sum += assignment.getWeight() / 100 * assignment.getScores().get(i);
                }
            }
            studentsAverages[i] = (int) Math.round(sum);
        }
        return studentsAverages;
    }

    /**
     * create and add a new assignment
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
    }


    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);
        System.out.printf("%-20s","");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n","Final Score");

        int[] averageGrade = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            boolean hasScores = true;
            for (Assignment assignment : assignments) {
                Integer grade = assignment.getScores().get(i);
                if (grade == null) {
                    hasScores = false;
                }
                System.out.printf("%15s", grade == null ? "-": grade);
            }
            System.out.printf("%15s\n", hasScores ? String.valueOf(averageGrade[i]) : "-");
        }
        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * make a simplified string of the course
     * @return a simplified string of the course
     */
    public String toSimplifiedString() {
        return String.format("%s, %s, %.2f, %s", courseId, courseName, credit, department.getDepartmentName());
    }

    @Override
    public String toString() {
        String startOfString = toSimplifiedString();

        for (Assignment assignment : assignments) {
            startOfString += ", " + assignment.toString();
        }
        for (Student student : registeredStudents) {
            startOfString += ", " + String.format("%s, %s, %s", student.getStudentId(), student.getStudentName(), student.getDepartment().getDepartmentName());
        }
        startOfString += ", " + (isAssignmentWeightValid() ? "valid" : "Not valid");
        return startOfString;
    }
}
