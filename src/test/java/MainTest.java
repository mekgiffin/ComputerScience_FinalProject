import org.example.Address;
import org.example.Department;
import org.example.Course;
import org.example.Student;
import org.example.Main;
import org.junit.jupiter.api.Test;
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
        String departmentName = "Computer Science";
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
        String departmentName = "Arts & Humanities";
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
    //wrote the tests for student but course is required, remove "String ignore = \"\"\" to see whats going on"
    String ignore = """
            
    @Test
    void testRegisterCourseNew() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);

        boolean expected = true;
        boolean answer = student.registerCourse(course);

        assertEquals(expected, answer);
    }
    
    @Test
    void testRegisterCourseTwice() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);
        student.registerCourse(course);

        boolean expected = false;
        boolean answer = student.registerCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterCourseAddsToStudentList() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);
        student.registerCourse(course);

        int expected = 1;
        int answer = student.getRegisteredCourses().size();

        assertEquals(expected, answer);
    }

    @Test
    void testRegisterCourseAddsToCourseList() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);
        student.registerCourse(course);

        int expected = 1;
        int answer = course.getRegisteredStudents().size();

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseRegistered() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);
        student.registerCourse(course);

        boolean expected = true;
        boolean answer = student.dropCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseNotRegistered() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);

        boolean expected = false;
        boolean answer = student.dropCourse(course);

        assertEquals(expected, answer);
    }

    @Test
    void testDropCourseRemovesFromBothLists() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming", 3, dept);
        student.registerCourse(course);
        student.dropCourse(course);

        int expected = 0;
        int answer = student.getRegisteredCourses().size() + course.getRegisteredStudents().size();

        assertEquals(expected, answer);
    }

    @Test
    void testToSimplifiedString() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);

        String expected = student.getStudentId() + ", Ethan Collins, Computer Science";
        String answer = student.toSimplifiedString();

        assertEquals(expected, answer);
    }

    @Test
    void testStudentIdFormat() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, dept);

        boolean expected = true;
        boolean answer = student.getStudentId().startsWith("S") && student.getStudentId().length() == 7;

        assertEquals(expected, answer);
    }

    @Test
    void testStudentIdIncreases() {
        Department dept = new Department("Computer Science");
        Student first = new Student("Ethan Collins", Student.Gender.MALE, null, dept);
        Student second = new Student("Ava Harrington", Student.Gender.FEMALE, null, dept);

        boolean expected = false;
        boolean answer = first.getStudentId().equals(second.getStudentId());

        assertEquals(expected, answer);
    }
""";
}
