import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("==== Student Management ====");

        boolean mainMenuRunning = true;
        int option = 0;

        do {
            System.out.println("==== Main Menu ====");
            System.out.println("<1> Register New Student");
            System.out.println("<2> View All Students");
            System.out.println("<3> Enter Student Marks");
            System.out.println("<4> View Student Marks");
            System.out.println("<5> Exit");
            System.out.print("Select an option: ");

            try {
                option = sc.nextInt();
                sc.nextLine();

            } catch (InputMismatchException ime) {
                System.out.println("Incorrect Input. Please try again.");
                sc.nextLine();
                continue;

            }

            switch (option) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    enterMarks();
                    break;
                case 4:
                    viewStudentMarks();
                    break;
                case 5:
                    System.out.println("Thank You, Goodbye!");
                    mainMenuRunning = false;
                    break;
                default:
                    System.out.println("Incorrect Input. Please try again.");
                    break;
            }

        } while (mainMenuRunning);
    }

    public static void registerStudent() {

        int studentAge = 0;
        Random rd = new Random();

        System.out.print("Enter student name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter student surname: ");
        String studentSurname = sc.nextLine();
        System.out.print("Enter student age: ");

        try {
            studentAge = sc.nextInt();
        } catch (InputMismatchException ime) {
            System.out.println("Incorrect Input. Please try again.");
            sc.nextLine();
            return;
        }

        int studentID = 100000 + rd.nextInt(900000);
        int[] studentMarks = { 0, 0, 0, 0 };
        sc.nextLine();

        System.out.println("Registering student: " + studentName + " " + studentSurname + "\nStudent ID: " + studentID);

        Student newStudent = new Student(studentName, studentSurname, studentAge, studentID, studentMarks);
        students.add(newStudent);

    }

    public static void viewStudents() {
        System.out.println("Viewing all students...");

        for (Student student : students) {
            System.out.println(student.toString());
        }
    }

    public static void enterMarks() {
        int studentID = 0;
        System.out.println("Entering student marks...\n");
        System.out.print("Enter Student ID: ");

        try {
            studentID = sc.nextInt();
        } catch (InputMismatchException ime) {
            System.out.println("Incorrect Input. Please try again.");
            sc.nextLine();
            return;
        }

        int[] marks = new int[4];
        boolean found = false;

        for (Student s : students) {

            if (studentID == s.getStudentID()) {
                found = true;

                for (int i = 0; i < s.getSubjects().length; i++) {
                    boolean validMark = false;
                    int mark = 0;
                    do {
                        System.out.print("Enter Mark for " + s.getSubjects()[i] + ": ");

                        try {
                            mark = sc.nextInt();
                        } catch (InputMismatchException ime) {
                            System.out.println("Incorrect Input. Please try again.");
                            sc.nextLine();
                            continue;
                        }

                        if (mark < 0 || mark > 100) {
                            System.out.println("Please enter a number between 0 and 100.");
                        } else {
                            validMark = true;
                            marks[i] = mark;
                        }

                    } while (!validMark);

                }
                s.setMarks(marks);
                System.out.println("Successfully Captured Marks!\n");
            }
        }

        if (!found) {
            System.out.println("User Not Found!");
        }
    }

    public static void viewStudentMarks() {
        System.out.println("Viewing student marks...");
        int totalMarks = 0;
        System.out.print("Enter Student ID: ");
        int studentID = 0;
        try {
            studentID = sc.nextInt();
        } catch ( InputMismatchException ime ) {
            System.out.println("Incorrect Input. Please try again.");
            sc.nextLine();
            return;
        }
        
        boolean found = false;

        for (Student s : students) {

            if (studentID == s.getStudentID()) {
                found = true;
                totalMarks = 0;
                System.out.println(s + "\n");

                for (int i = 0; i < s.getSubjects().length; i++) {
                    System.out.println(s.getSubjects()[i] + " \t\t\t\t" + s.getMarks()[i]);
                    totalMarks += s.getMarks()[i];
                }

                System.out.println("Average: " + s.calcAverage());
            }
        }
        if (!found) {
            System.out.println("User Not Found!");
        }
    }

}