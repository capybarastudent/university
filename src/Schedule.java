import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Schedule {
    private String semester;
    private List<Lesson> lessons = new ArrayList<>();

    public Schedule(String semester) {
        this.semester = semester;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public List<Lesson> getLessons() {
        return lessons;
    }

    /**
     * добавляет занятие если оно не конфликтует с существ
     * и группа помещается в аудиторию
     */
    public boolean addLesson(Lesson lesson) {
        if (lesson == null || !lesson.fitsClassroom()) {
            return false;
        }

        for (Lesson existing : lessons) {
            if (existing.conflictsWith(lesson)) {
                return false;
            }
        }

        lessons.add(lesson);
        return true;
    }

    public List<Lesson> lessonsOf(Group group) {
        List<Lesson> result = new ArrayList<>();

        for (Lesson lesson : lessons) {
            if (lesson.getGroup() != null && lesson.getGroup().equals(group)) {
                result.add(lesson);
            }
        }

        return result;
    }

    public List<Lesson> sortedLessonsOf(Group group) {
        List<Lesson> result = lessonsOf(group);
        result.sort(Comparator.comparing(Lesson::getDay, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(Lesson::getPairNumber));
        return result;
    }

    /**
     * возвращает сумму часов у преподавателя
     * по дисциплинам, которые у него стоят в расписании
     */
    public int teacherLoad(Teacher teacher) {
        int load = 0;

        for (Lesson lesson : lessons) {
            if (lesson.getTeacher() != null && lesson.getTeacher().equals(teacher)) {
                if (lesson.getDiscipline() != null) {
                    load += lesson.getDiscipline().getHours();
                }
            }
        }

        return load;
    }

    @Override
    public String toString() {
        return "Schedule{semester='" + semester + "', lessons=" + lessons + "}";
    }
}