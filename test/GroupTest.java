import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GroupTest {
    private final Group group = new Group("ИС-21", 2);
    private final Student student = new Student("Иванов", "101");

    @Test
    @DisplayName("Добавление студента увеличивает размер группы")
    void enroll() {
        group.addStudent(student);

        assertEquals(1, group.size());
        assertEquals(java.util.List.of(student), group.getStudents());
    }

    @Test
    @DisplayName("Пустая запись не попадает в группу")
    void ignoreNull() {
        group.addStudent(null);

        assertTrue(group.getStudents().isEmpty());
    }

    @Test
    @DisplayName("Повторное удаление студента не меняет состав группы")
    void removeOnce() {
        group.addStudent(student);

        assertTrue(group.removeStudent(student));
        assertFalse(group.removeStudent(student));
        assertEquals(0, group.size());
    }

    @Test
    @DisplayName("При переводе на следующий курс состав группы сохраняется")
    void promote() {
        group.addStudent(student);

        group.setCourse(group.getCourse() + 1);
        group.setName("ИС-31");

        assertEquals(3, group.getCourse());
        assertEquals("ИС-31", group.getName());
        assertTrue(group.getStudents().contains(student));
    }
}
