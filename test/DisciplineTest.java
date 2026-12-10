import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DisciplineTest {
    @Test
    @DisplayName("Изменение часов дисциплины отражается в нагрузке преподавателя")
    void updateHours() {
        Discipline subject = new Discipline("Java", 2);
        Teacher teacher = new Teacher("Иванов", "Доцент", "ИТ");
        Schedule schedule = new Schedule("Осень");
        schedule.addLesson(new Lesson(Weekday.MONDAY, 1, LessonType.LAB,
                new Group("ИС-21", 2), teacher, subject, new Classroom("101", 10, true)));

        subject.setName("Основы Java");
        subject.setHours(4);

        assertEquals("Основы Java", subject.getName());
        assertEquals(4, schedule.teacherLoad(teacher));
    }
}
