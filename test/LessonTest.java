import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class LessonTest {
    private final Group group = new Group("ИС-21", 2);
    private final Teacher teacher = new Teacher("Иванов", "Доцент", "ИТ");
    private final Classroom room = new Classroom("101", 1, true);
    private final Discipline subject = new Discipline("Java", 2);
    private Lesson lesson;
    private Lesson other;

    @BeforeEach
    void setUp() {
        lesson = new Lesson(Weekday.MONDAY, 1, LessonType.LECTURE, group, teacher, subject, room);
        other = new Lesson(Weekday.MONDAY, 1, LessonType.LAB, new Group("ИС-22", 2),
                new Teacher("Петров", "Доцент", "ИТ"), subject, new Classroom("102", 20, false));
    }

    @Test
    @DisplayName("Разные группы с разными преподавателями могут заниматься одновременно")
    void independentLessons() {
        assertFalse(lesson.conflictsWith(other));
        assertFalse(lesson.conflictsWith(null));
    }

    @Test
    @DisplayName("Один преподаватель не может вести две пары одновременно")
    void sameTeacher() {
        other.setTeacher(teacher);

        assertTrue(lesson.conflictsWith(other));
    }

    @Test
    @DisplayName("Одна группа не может посещать две пары одновременно")
    void sameGroup() {
        other.setGroup(group);

        assertTrue(lesson.conflictsWith(other));
    }

    @Test
    @DisplayName("Перенос пары на другой день освобождает аудиторию")
    void changeDay() {
        other.setClassroom(room);
        assertTrue(lesson.conflictsWith(other));

        other.setDay(Weekday.TUESDAY);

        assertEquals(Weekday.TUESDAY, other.getDay());
        assertFalse(lesson.conflictsWith(other));
    }

    @Test
    @DisplayName("Для второй пары можно повторно использовать ту же аудиторию")
    void nextPair() {
        other.setClassroom(room);
        other.setPairNumber(2);

        assertEquals(2, other.getPairNumber());
        assertSame(room, other.getClassroom());
        assertFalse(lesson.conflictsWith(other));
    }

    @Test
    @DisplayName("Группа помещается, когда мест ровно по числу студентов")
    void exactCapacity() {
        group.addStudent(new Student("Анна", "101"));

        assertTrue(lesson.fitsClassroom());
    }

    @Test
    @DisplayName("Расписание отклоняет занятие, если не хватает одного места")
    void tooManyStudents() {
        group.addStudent(new Student("Анна", "101"));
        group.addStudent(new Student("Иван", "102"));
        Schedule schedule = new Schedule("Осень");

        assertFalse(schedule.addLesson(lesson));
        assertTrue(schedule.getLessons().isEmpty());
    }

    @Test
    @DisplayName("Без аудитории или группы нельзя подтвердить размещение")
    void missingDetails() {
        lesson.setClassroom(null);
        other.setGroup(null);

        assertFalse(lesson.fitsClassroom());
        assertFalse(other.fitsClassroom());
    }

    @Test
    @DisplayName("При замене лекции на практику сохраняется преподаватель")
    void replaceSubject() {
        Discipline replacement = new Discipline("SQL", 4);

        lesson.setType(LessonType.PRACTICE);
        lesson.setDiscipline(replacement);

        assertEquals(LessonType.PRACTICE, lesson.getType());
        assertSame(replacement, lesson.getDiscipline());
        assertSame(teacher, lesson.getTeacher());
    }
}
