public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
        }
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade >= 0 && scienceGrade <= 100) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
        }
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getAverage() {
        return (getMathGrade() + getScienceGrade()) / 2;
    }

    public String getStatus() {
        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public void displayInfo() {
        System.out.println("====================================");
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Math Grade: " + getMathGrade());
        System.out.println("Science Grade: " + getScienceGrade());
        System.out.println("Average Score: " + getAverage());
        System.out.println("Status: " + getStatus());
        System.out.println("====================================");
    }

    public static int getStudentCount() {
        return studentCount;
    }

}
