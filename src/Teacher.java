public class Teacher extends Person {
    private String position;
    private String department;

    public Teacher(String name, String position, String department) {
        super(name);
        this.position = position;
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Teacher{name='" + getName() + "', position='" + position +
                "', department='" + department + "'}";
    }
}