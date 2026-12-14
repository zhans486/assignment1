public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student topStudent = null;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (topStudent == null ||
                    arr[i].getGpa() > topStudent.getGpa()) {
                    topStudent = arr[i];
                }
            }
        }
        return topStudent;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student[] students = new Student[5];

        students[0] = new Student("Aruzhan", "S001", "Computer Science");
        students[1] = new Student("Dias", "S002", "Information Systems");
        students[2] = new Student("Madina", "S003", "Data Science");
        students[3] = new Student("Alikhan", "S004", "Software Engineering");
        students[4] = new Student("Amina", "S005", "Cybersecurity");

        students[0].updateGPA(3.8);
        students[0].addCredits(90);

        students[1].updateGPA(3.2);
        students[1].addCredits(75);

        students[2].updateGPA(3.9);
        students[2].addCredits(105);

        students[3].updateGPA(3.4);
        students[3].addCredits(60);

        students[4].updateGPA(3.6);
        students[4].addCredits(85);

        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("\n--- All Students ---");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("Object-Oriented Programming", "Mr. Smith", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n--- Course Information ---");
        System.out.println(course);
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        Student highestCredit = course.highestCreditStudent();
        System.out.println("Student with the highest credits: " + highestCredit);

        System.out.println("\n--- Student Array Processing ---");
        Student topStudent = getTopStudent(students);
        System.out.println("Student with the highest GPA: " + topStudent);
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }
}
