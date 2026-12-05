public class Main {
    public static void main(String[] args) {
        Group group = new Group("ИС-21", 2);
        group.addStudent(new Student("Иванов И.И.", "123456"));
        group.addStudent(new Student("Петров П.П.", "123457"));

        Teacher teacher = new Teacher("Сидоров А.А.", "доцент", "Кафедра ИТ");
        Discipline discipline = new Discipline("Программирование", 72);
        Classroom classroom = new Classroom("А-101", 30, true);

        Lesson lesson = new Lesson(
                Weekday.MONDAY,
                1,
                LessonType.LECTURE,
                group,
                teacher,
                discipline,
                classroom
        );

        Schedule schedule = new Schedule("Осень 2025");
        System.out.println("Занятие добавлено: " + schedule.addLesson(lesson));
        System.out.println("Занятий у группы: " + schedule.lessonsOf(group).size());
        System.out.println("Нагрузка преподавателя: " + schedule.teacherLoad(teacher));
        System.out.println(schedule);
    }
}