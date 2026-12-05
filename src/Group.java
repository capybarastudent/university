import java.util.ArrayList;
import java.util.List;

public class Group {
    private String name;
    private int course;
    private List<Student> students = new ArrayList<>();

    public Group(String name, int course) {
        this.name = name;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    public boolean removeStudent(Student student) {
        return students.remove(student);
    }

    public int size() {
        return students.size();
    }

    @Override
    public String toString() {
        return "Group{name='" + name + "', course=" + course +
                ", students=" + students.size() + "}";
    }
}