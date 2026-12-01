
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static final int STUDENTS = 5;
    static final int SUBJECTS = 3;

    public static void main(String[] args) {

        String[] names = new String[STUDENTS];
        int[][] grades = new int[STUDENTS][SUBJECTS];

        // Step 1: Enter Students Data
        for (int i = 0; i < STUDENTS; i++) {

            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = sc.nextLine();

            for (int j = 0; j < SUBJECTS; j++) {

                System.out.print("Enter grade for subject "
                        + (j + 1) + ": ");

                int grade = sc.nextInt();

                while (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade.");

                    System.out.print("Enter grade again: ");
                    grade = sc.nextInt();
                }

                grades[i][j] = grade;
            }

            sc.nextLine();
        }

        // Step 2: Main Menu
        int choice;

        do {

            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students.");
            System.out.println("5. Display Subject Statistics.");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    showStudents(names);
                    break;

                case 2:
                    showGrades(names, grades);
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String searchName = sc.nextLine();

                    searchStudent(names, grades, searchName);
                    break;

                case 4:
                    countPassedStudents(grades);
                    break;

                case 5:
                    showSubjectStatistics(grades);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }

    // Show All Students
    public static void showStudents(String[] names) {

        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    // Show All Grades
    public static void showGrades(String[] names, int[][] grades) {

        for (int i = 0; i < names.length; i++) {

            System.out.println("\nStudent: " + names[i]);

            for (int j = 0; j < grades[i].length; j++) {

                System.out.println("Subject " + (j + 1)
                        + ": " + grades[i][j]
                        + " (" + getLetterGrade(grades[i][j]) + ")");
            }
        }
    }

    // Search Student
    public static void searchStudent(
            String[] names, int[][] grades, String searchName) {

        boolean found = false;

        for (int i = 0; i < names.length; i++) {

            if (names[i].equalsIgnoreCase(searchName)) {

                found = true;

                System.out.println("\nStudent: " + names[i]);

                for (int j = 0; j < grades[i].length; j++) {

                    System.out.println("Subject " + (j + 1)
                            + ": " + grades[i][j]
                            + " (" + getLetterGrade(grades[i][j]) + ")");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Count Passed Students
    public static void countPassedStudents(int[][] grades) {

        int passed = 0;

        for (int i = 0; i < grades.length; i++) {

            boolean studentPassed = true;

            for (int j = 0; j < grades[i].length; j++) {

                if (grades[i][j] < 50) {
                    studentPassed = false;
                    break;
                }
            }

            if (studentPassed) {
                passed++;
            }
        }

        System.out.println("Passed Students: " + passed);
    }

    // Subject Statistics
    public static void showSubjectStatistics(int[][] grades) {

        for (int j = 0; j < SUBJECTS; j++) {

            int sum = 0;
            int highest = grades[0][j];

            for (int i = 0; i < grades.length; i++) {

                sum += grades[i][j];

                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                }
            }

            double average = (double) sum / grades.length;

            System.out.println("\nSubject " + (j + 1));
            System.out.println("Average: " + average);
            System.out.println("Highest Grade: " + highest);
        }
    }

    // Letter Grade
    public static char getLetterGrade(int grade) {

        if (grade >= 85) {
            return 'A';
        } else if (grade >= 75) {
            return 'B';
        } else if (grade >= 65) {
            return 'C';
        } else if (grade >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
