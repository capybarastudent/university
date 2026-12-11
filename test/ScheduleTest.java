import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleTest {
    private Schedule schedule;
    private Lesson lesson;
    private Group group;
    private Teacher teacher;
    private Classroom classroom;

    @BeforeEach
    void setUp() {
        schedule = new Schedule("Первый");
        group = new Group("20130", 1);
        teacher = new Teacher("Иванов Иван Иванович", "Старший преподаватель", "КВТиТ");
        classroom = new Classroom("101", 30, true);
        lesson = lecture(1, group, new Discipline("Java", 2));
    }

    private Lesson lecture(int pair, Group students, Discipline subject) {
        return new Lesson(Weekday.MONDAY, pair, LessonType.LECTURE,
                students, teacher, subject, classroom);
    }

    @Test
    @DisplayName("В понедельник у преподавателя три пары")
    void getLessons() {
        Lesson second = lecture(2, group, new Discipline("Алгоритмы", 4));
        Lesson third = lecture(3, group, new Discipline("Базы данных", 2));
        schedule.addLesson(lesson);
        schedule.addLesson(second);
        schedule.addLesson(third);

        assertEquals(List.of(lesson, second, third), schedule.getLessons());
    }

    @Test
    @DisplayName("Свободную пару можно добавить")
    void addLesson() {
        boolean added = schedule.addLesson(lesson);

        assertTrue(added);
        assertEquals(List.of(lesson), schedule.getLessons());
    }

    @Test
    @DisplayName("Конфликтующее занятие отклоняется")
    void rejectConflict() {
        schedule.addLesson(lesson);
        Lesson conflict = lecture(1, group, new Discipline("Алгоритмы", 4));

        assertFalse(schedule.addLesson(conflict));
        assertEquals(List.of(lesson), schedule.getLessons());
    }

    @Test
    @DisplayName("При передаче null расписание остаётся пустым")
    void rejectNull() {
        assertFalse(schedule.addLesson(null));
        assertTrue(schedule.getLessons().isEmpty());
    }

    @Test
    @DisplayName("В выборку попадают только занятия выбранной группы")
    void lessonsOf() {
        schedule.addLesson(lesson);
        schedule.addLesson(lecture(2, new Group("20131", 1), new Discipline("Java", 2)));

        List<Lesson> result = schedule.lessonsOf(group);

        assertEquals(List.of(lesson), result);
    }

    @Test
    @DisplayName("Без занятий нагрузка равна нулю")
    void emptyLoad() {
        assertEquals(0, schedule.teacherLoad(teacher));
    }

    @Test
    @DisplayName("Нагрузка складывается из двух и четырёх часов")
    void teacherLoad() {
        // Arrange
        schedule.addLesson(lesson);
        schedule.addLesson(lecture(2, group, new Discipline("Алгоритмы", 4)));

        // Act
        int hours = schedule.teacherLoad(teacher);

        // Assert
        assertEquals(6, hours);
    }

    @Test
    @DisplayName("Пары группы идут по дням недели, а внутри дня — по номеру")
    void sortGroupLessonsByDayAndPair() {
        Lesson tuesday = lecture(1, group, lesson.getDiscipline());
        tuesday.setDay(Weekday.TUESDAY);
        Lesson mondayThird = lecture(3, group, lesson.getDiscipline());
        Lesson otherGroup = lecture(2, new Group("20131", 1), lesson.getDiscipline());
        List<Lesson> original = List.of(tuesday, mondayThird, otherGroup, lesson);
        for (Lesson item : original) {
            assertTrue(schedule.addLesson(item));
        }

        List<Lesson> sorted = schedule.sortedLessonsOf(group);

        assertEquals(List.of(lesson, mondayThird, tuesday), sorted);
        sorted.clear();
        assertEquals(original, schedule.getLessons());
    }
}
