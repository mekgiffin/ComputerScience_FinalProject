import org.example.*;
import org.example.util.Util;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class MainTest {

    @Test
    void testIsPostalCodeValidBasic() {
        String postalCode = "H3A1B2";
        boolean expected = true;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsPostalCodeValidLowercase() {
        String postalCode = "h3a1b2";
        boolean expected = true;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsPostalCodeValidTooShort() {
        String postalCode = "H3A1B";
        boolean expected = false;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsPostalCodeValidTooLong() {
        String postalCode = "H3A1B2C";
        boolean expected = false;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsPostalCodeValidWrongOrder() {
        String postalCode = "3HA1B2";
        boolean expected = false;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsPostalCodeValidWithDifferentChar() {
        String postalCode = "U%8K 1&H4#";
        boolean expected = true;
        boolean answer = Address.isPostalCodeValid(postalCode);

        assertEquals(expected, answer);
    }

    @Test
    void testIsDepartmentNameValidBasic() {
        String departmentName = "Physics";
        boolean expected = true;
        boolean answer = Department.isDepartmentNameValid(departmentName);

        assertEquals(expected, answer);
    }

    @Test
    void testIsDepartmentNameValidWithSpaces() {
        String departmentName = "Computer science";
        boolean expected = true;
        boolean answer = Department.isDepartmentNameValid(departmentName);

        assertEquals(expected, answer);
    }

    @Test
    void testIsDepartmentNameValidWithDigit() {
        String departmentName = "Math101";
        boolean expected = false;
        boolean answer = Department.isDepartmentNameValid(departmentName);

        assertEquals(expected, answer);
    }

    @Test
    void testIsDepartmentNameValidWithSymbol() {
        String departmentName = "Science of magic & otherworldly travels";
        boolean expected = false;
        boolean answer = Department.isDepartmentNameValid(departmentName);

        assertEquals(expected, answer);
    }

    @Test
    void testIsDepartmentNameValidEmpty() {
        String departmentName = "";
        boolean expected = false;
        boolean answer = Department.isDepartmentNameValid(departmentName);

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterCourseNew() {
        Department dept = new Department("All Sciences");
        Student student = new Student("Senku Ishigami", Student.Gender.MALE, null, dept);
        Course course = new Course("Physics", 3, dept);

        boolean expected = true;
        boolean answer = student.registerCourse(course);

        assertEquals(expected, answer);
    }
    
    @Test
    void testRegisterCourseTwice() {
        Department dept = new Department("Power Control");
        Student student = new Student("Izuku Midoriya", Student.Gender.MALE, null, dept);
        Course course = new Course("Quirks", 3, dept);
        student.registerCourse(course);

        boolean expected = false;
        boolean answer = student.registerCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterCourseAddsToStudentList() {
        Department dept = new Department("Magic");
        Student student = new Student("Frieren TheSlayer", Student.Gender.FEMALE, null, dept);
        Course course = new Course("Killing Demons", 3, dept);
        student.registerCourse(course);

        int expected = 1;
        int answer = student.getRegisteredCourses().size();

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterCourseAddsToCourseList() {
        Department dept = new Department("Piratry");
        Student student = new Student("Monkey DLuffy", Student.Gender.MALE, null, dept);
        Course course = new Course("Navigation", 3, dept);
        student.registerCourse(course);

        int expected = 1;
        int answer = course.getRegisteredStudents().size();

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseRegistered() {
        Department dept = new Department("Music");
        Student student = new Student("ADO", Student.Gender.FEMALE, null, dept);
        Course course = new Course("Japanese Pop", 3, dept);
        student.registerCourse(course);

        boolean expected = true;
        boolean answer = student.dropCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseNotRegistered() {
        Department dept = new Department("Plants and Poisons");
        Student student = new Student("Jinshi", Student.Gender.MALE, null, dept);
        Course course = new Course("Plants for dummies", 3, dept);

        boolean expected = false;
        boolean answer = student.dropCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseRemovesFromBothLists() {
        Department dept = new Department("Plants and Poisons");
        Student student = new Student("Maomao", Student.Gender.FEMALE, null, dept);
        Course course = new Course("Plants for dummies", 3, dept);
        student.registerCourse(course);
        student.dropCourse(course);

        int expected = 0;
        int answer = student.getRegisteredCourses().size() + course.getRegisteredStudents().size();

        assertEquals(expected, answer);
    }

    @Test
    void testToSimplifiedString() {
        Department dept = new Department("Game Making");
        Student student = new Student("Toby Fox", Student.Gender.MALE, null, dept);

        String expected = student.getStudentId() + ", Toby Fox, Game Making";
        String answer = student.toSimplifiedString();

        assertEquals(expected, answer);
    }

    @Test
    void testCalcAssignmentAvgBasic() {
        Assignment assignment = new Assignment("Exam01", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90.0;
        double answer = assignment.calcAssignmentAvg();

        assertEquals(expected, answer, 0.0001);
    }

    @Test
    void testCalcAssignmentAvgEmpty() {
        Assignment assignment = new Assignment("Exam01", 50);

        double expected = 0;
        double answer = assignment.calcAssignmentAvg();

        assertEquals(expected, answer, 0.0001);
    }

    @Test
    void testCalcAssignmentAvgIgnoresNull() {
        Assignment assignment = new Assignment("Exam01", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        double expected = 90.0;
        double answer = assignment.calcAssignmentAvg();

        assertEquals(expected, answer, 0.0001);
    }

    @Test
    void testAssignmentToString() {
        Assignment assignment = new Assignment("Exam01", 35);

        String expected = "Assignment{weight=35.0, assignmentName='Exam01', assignmentId='"
                + assignment.getAssignmentId() + "'}";
        String answer = assignment.toString();

        assertEquals(expected, answer);
    }

    @Test
    void testIsAssignmentWeightValidTrue() {
        Department dept = new Department("Drawing");
        Course course = new Course("Magic circles", 3, dept);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);

        boolean expected = true;
        boolean answer = course.isAssignmentWeightValid();

        assertEquals(expected, answer);
    }

    @Test
    void testIsAssignmentWeightValidFalse() {
        Department dept = new Department("Cooking");
        Course course = new Course("Bakery", 3, dept);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 50);

        boolean expected = false;
        boolean answer = course.isAssignmentWeightValid();

        assertEquals(expected, answer);
    }

    @Test
    void testAddAssignmentAddsToList() {
        Department dept = new Department("Swordsmanship");
        Course course = new Course("Three Sword Style", 3, dept);
        course.addAssignment("Assignment01", 20);
        course.addAssignment("Assignment02", 30);

        int expected = 2;
        int answer = course.getAssignments().size();

        assertEquals(expected, answer);
    }

    @Test
    void testAddAssignmentAddsNullForExistingStudent() {
        Department dept = new Department("Singing");
        Student student = new Student("Hatsune Miku", Student.Gender.FEMALE, null, dept);
        Course course = new Course("Vocaloid", 3, dept);
        student.registerCourse(course);
        course.addAssignment("Assignment01", 20);

        int expected = 1;
        int answer = course.getAssignments().get(0).getScores().size();

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterStudentAddsNullToAssignment() {
        Department dept = new Department("Bizarre adventures");
        Student student = new Student("Josuke Higashikata", Student.Gender.MALE, null, dept);
        Course course = new Course("Healing and Fixing", 3, dept);
        course.addAssignment("Assignment01", 50);
        course.registerStudent(student);

        Integer expected = null;
        Integer answer = course.getAssignments().get(0).getScores().get(0);

        assertEquals(expected, answer);
    }

    @Test
    void testCalcStudentsAverageBasic() {
        Department dept = new Department("Bizarre Adventures");
        Student ethan = new Student("Jotaro Kujo", Student.Gender.MALE, null, dept);
        Student lucas = new Student("Jolyne Cujoh", Student.Gender.FEMALE, null, dept);
        Course course = new Course("Beating Priests", 3, dept);
        course.addAssignment("White Snake", 20);
        course.addAssignment("C Moon", 30);
        course.addAssignment("Made In Heaven", 50);
        ethan.registerCourse(course);
        lucas.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(2).getScores().set(0, 70);
        course.getAssignments().get(0).getScores().set(1, 100);
        course.getAssignments().get(1).getScores().set(1, 60);
        course.getAssignments().get(2).getScores().set(1, 80);

        int[] expected = {78, 78};
        int[] answer = course.calcStudentsAverage();

        assertArrayEquals(expected, answer);
    }

    @Test
    void testCalcStudentsAverageNullCountsAsZero() {
        Department dept = new Department("Volleyball");
        Student student = new Student("Shoyo Hinata", Student.Gender.MALE, null, dept);
        Course course = new Course("Jumping", 3, dept);
        course.addAssignment("Assignment01", 50);
        course.addAssignment("Exam01", 50);
        student.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 80);

        int[] expected = {40};
        int[] answer = course.calcStudentsAverage();

        assertArrayEquals(expected, answer);
    }

    @Test
    void testGenerateScoresNotNull() {
        Department dept = new Department("Ninja");
        Student student = new Student("Naruto Uzumaki", Student.Gender.MALE, null, dept);
        Course course = new Course("Shadow Clones", 3, dept);
        course.addAssignment("Chunin Exam", 100);
        student.registerCourse(course);
        course.generateScores();

        boolean expected = true;
        boolean answer = course.getAssignments().get(0).getScores().get(0) != null;

        assertEquals(expected, answer);
    }

    @Test
    void testGenerateScoresInRange() {
        Department dept = new Department("Hunting");
        Student student = new Student("Gon Freecss", Student.Gender.MALE, null, dept);
        Course course = new Course("Fishing", 3, dept);
        course.addAssignment("Examen Hunter", 100);
        student.registerCourse(course);
        course.generateScores();
        int score = course.getAssignments().get(0).getScores().get(0);

        boolean expected = true;
        boolean answer = score >= 0 && score <= 100;

        assertEquals(expected, answer);
    }

    @Test
    void testCourseToSimplifiedString() {
        Department dept = new Department("Physics Lab");
        Course course = new Course("Physics", 3, dept);

        String expected = course.getCourseId() + ", Physics, 3.00, Physics Lab";
        String answer = course.toSimplifiedString();

        assertEquals(expected, answer);
    }

    @Test
    void testCourseToStringNotValid() {
        Department dept = new Department("Mecha");
        Course course = new Course("Piloting", 3, dept);
        course.addAssignment("Exam01", 50);

        boolean expected = true;
        boolean answer = course.toString().endsWith("Not valid");

        assertEquals(expected, answer);
    }

    @Test
    void testCourseToStringValid() {
        Department dept = new Department("Spirits");
        Course course = new Course("Exorcism", 3, dept);
        course.addAssignment("Exam01", 100);

        boolean expected = true;
        boolean answer = course.toString().endsWith(", valid");

        assertEquals(expected, answer);
    }

    @Test
    void testToTitleCaseBasic() {
        String expected = "Finnegan Griffin Kvale";
        String answer = Util.toTitleCase("finnegan griffin kvale");

        assertEquals(expected, answer);
    }

    @Test
    void testToTitleCaseMixedCase() {
        String expected = "Computer Science And Math";
        String answer = Util.toTitleCase("cOMpuTEr scIeNCe aNd mAtH");

        assertEquals(expected, answer);
    }
}

