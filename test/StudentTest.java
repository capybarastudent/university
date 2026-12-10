import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    @Test
    @DisplayName("После смены фамилии и зачётки студент остаётся в группе")
    void updateRecord() {
        Group group = new Group("ИС-21", 2);
        Student student = new Student("Иванова", "101");
        group.addStudent(student);

        student.setName("Петрова");
        student.setRecordBook("202");

        Student enrolled = group.getStudents().get(0);
        assertEquals("Петрова", enrolled.getName());
        assertEquals("202", enrolled.getRecordBook());
        assertTrue(enrolled.toString().contains("202"));
    }
}
