import java.util.Scanner;

public class Main {
    public static void displayAllStudents(Student[] students) {
        System.out.println("Total Students: " + Student.getStudentCount());
        for (Student student : students) {
            System.out.println("Student Info:");
            student.displayInfo();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentNumber;

        do {
            System.out.println("Enter number of students:");
            studentNumber = sc.nextInt();

        } while (studentNumber <= 0);
        Student[] students = new Student[studentNumber];
        for (int i = 0; i < studentNumber; i++) {

            boolean isExist = false;
            int id;
            do {
                isExist = false;

                System.out.println("Enter student ID:");
                id = sc.nextInt();
                for (int j = 0; j < i; j++) {
                    if (students[j].getId() == id) {
                        System.out.println("Student ID is already in use");
                        isExist = true;
                        break;
                    }
                }

            } while (isExist);
            String name = "";
            double mathGrade = 0;
            double scienceGrade = 0;
            sc.nextLine();
            do {
                System.out.println("Enter student name:");

                name = sc.nextLine();

            } while (name == null || name.isEmpty());
            do {

                System.out.println("Enter student math grade:");
                mathGrade = sc.nextDouble();

                if (mathGrade < 0 || mathGrade > 100) {
                    System.out.println("Invalid grade! Enter a value between 0 and 100.");
                }

            } while (mathGrade < 0 || mathGrade > 100);
            do {

                System.out.println("Enter student science grade:");
                scienceGrade = sc.nextDouble();

                if (scienceGrade < 0 || scienceGrade > 100) {
                    System.out.println("Invalid grade! Enter a value between 0 and 100.");
                }

            } while (scienceGrade < 0 || scienceGrade > 100);

            students[i] = new Student(id, name, mathGrade, scienceGrade);
            System.out.println("====================================");

        }
        startMenu(students, sc);
    }

    public static void displayMenu() {
        /*
         *  Display All Students
        2. Search Student by ID
        3. Update Student Grades
        4. Display Highest Average
        5. Display Passed Students
        6. Display Pass/Fail Totals
        0. Exit
        *
        * */
        System.out.println("Menu");
        System.out.println("1. Display All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Update Student Grades");
        System.out.println("4. Display Highest Average");
        System.out.println("5. Display Passed Students");
        System.out.println("6. Display Pass/Fail Totals");
        System.out.println("0. Exit");
    }

    public static void startMenu(Student[] students, Scanner sc) {
        int choice;
        do {
            displayMenu();
            System.out.println("Enter Your Choice");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    displayAllStudents(students);
                    break;
                case 2:
                    searchStudent(students, sc);
                    break;
                case 3:
                    updateStudentGrades(students, sc);
                    break;
                case 4:
                    displayHighestAverage(students);
                    break;
                case 5:
                    displayPassedStudents(students);
                    break;
                case 6:
                    displayPassFailTotals(students);
                    break;
                case 0:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
    }

    public static Student searchStudentById(Student[] students, int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public static void searchStudent(Student[] students, Scanner sc) {
        System.out.println("Enter Student ID");
        int id = sc.nextInt();
        Student s = searchStudentById(students, id);
        if (s != null) {
            System.out.println("Student Info:");
            s.displayInfo();
        } else {
            System.out.println("Student Not Found");
        }
    }

    public static void updateStudentGrades(Student[] students, Scanner sc) {
        System.out.println("Enter Student ID");
        int id = sc.nextInt();
        Student s = searchStudentById(students, id);
        if (s != null) {
            System.out.println("Update Student Grades");
            double grade;
            do {
                System.out.println("Update Math Gade Enter new Grade");
                grade = sc.nextDouble();
                s.setMathGrade(grade);
            } while (grade < 0 || grade > 100);
            do {
                System.out.println("Update Science Gade Enter new Grade");
                grade = sc.nextDouble();
                s.setScienceGrade(grade);

            } while (grade < 0 || grade > 100);
            s.displayInfo();
        } else {
            System.out.println("Student not found");
        }

    }

    public static void displayHighestAverage(Student[] students) {

        Student highestStudent = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > highestStudent.getAverage()) {
                highestStudent = students[i];
            }
        }
        System.out.println("Highest Average:");
        highestStudent.displayInfo();
    }

    public static void displayPassedStudents(Student[] students) {
        boolean foundPassed = false;
        for (Student student : students) {
            if (student.getAverage() >= 60) {
                foundPassed = true;
                student.displayInfo();
            }
        }
        if (!foundPassed) {
            System.out.println("Passed Students Not Found");
        }
    }

    public static void displayPassFailTotals(Student[] students){
        int passCounter=0;
        int failCounter=0;
        for (Student student : students) {
            if(student.getStatus().equals("Pass")){
                passCounter++;

            }else if(student.getStatus().equals("Fail")){
                failCounter++;
            }
        }
        System.out.println("pass Counter: "+passCounter);
        System.out.println("fail Counter: "+failCounter);
    }


}