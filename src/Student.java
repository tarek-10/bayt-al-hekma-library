public class Student extends Member {
    private final int grade;

    public Student(int id, String name, int grade ) {
        super(id, name, 3);
        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Grade must be between 1 and 12");
        }
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getType() {
        return "Student";
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
