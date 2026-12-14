public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Array size must be greater than zero.");
        }

        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[arraySize];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Student index is outside the array.");
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                total += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null ||
                    students[i].getCredits() > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }

        return "Course{name='" + courseName
            + "', instructor='" + instructor
            + "', enrolledStudents=" + count
            + "/" + students.length + "}";
    }
}
