import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeacherTest {
    @Test
    @DisplayName("После перевода на другую кафедру в карточке остаётся имя преподавателя")
    void transfer() {
        Teacher teacher = new Teacher("Иванов", "Ассистент", "ИТ");

        teacher.setDepartment("Математика");
        teacher.setPosition("Доцент");

        assertEquals("Иванов", teacher.getName());
        assertEquals("Доцент", teacher.getPosition());
        assertEquals("Математика", teacher.getDepartment());
        assertTrue(teacher.toString().contains("Математика"));
    }
}
