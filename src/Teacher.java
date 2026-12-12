public class Teacher extends Member {
    private final String department;

    public Teacher(int id, String name, String department) {
        super(id, name, 5);
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be null or blank");
        }
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getType() {
        return "Teacher";
    }

    @Override
    public String getExtraDetail() {
        return "Department : " + getDepartment();
    }
}
