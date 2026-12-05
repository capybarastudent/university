public class Lesson {
    private Weekday day;
    private int pairNumber;
    private LessonType type;
    private Group group;
    private Teacher teacher;
    private Discipline discipline;
    private Classroom classroom;

    public Lesson(Weekday day, int pairNumber, LessonType type,
                  Group group, Teacher teacher,
                  Discipline discipline, Classroom classroom) {
        this.day = day;
        this.pairNumber = pairNumber;
        this.type = type;
        this.group = group;
        this.teacher = teacher;
        this.discipline = discipline;
        this.classroom = classroom;
    }

    public Weekday getDay() {
        return day;
    }

    public void setDay(Weekday day) {
        this.day = day;
    }

    public int getPairNumber() {
        return pairNumber;
    }

    public void setPairNumber(int pairNumber) {
        this.pairNumber = pairNumber;
    }

    public LessonType getType() {
        return type;
    }

    public void setType(LessonType type) {
        this.type = type;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public void setDiscipline(Discipline discipline) {
        this.discipline = discipline;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    /**
     * проеверфт конфликтуют ли занятия, если совпадают день и номер пары,
     * а также совпадает группа, преподаватель или аудитория
     */
    public boolean conflictsWith(Lesson other) {
        if (other == null) {
            return false;
        }

        if (this.day != other.day || this.pairNumber != other.pairNumber) {
            return false;
        }

        boolean sameGroup = this.group != null && this.group == other.group;
        boolean sameTeacher = this.teacher != null && this.teacher == other.teacher;
        boolean sameClassroom = this.classroom != null && this.classroom == other.classroom;

        return sameGroup || sameTeacher || sameClassroom;
    }

    /**
     * проверяет помещается ли группа в аудиторию
     */
    public boolean fitsClassroom() {
        if (group == null || classroom == null) {
            return false;
        }
        return classroom.getCapacity() >= group.size();
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "day=" + day +
                ", pairNumber=" + pairNumber +
                ", type=" + type +
                ", group=" + (group != null ? group.getName() : "null") +
                ", teacher=" + (teacher != null ? teacher.getName() : "null") +
                ", discipline=" + (discipline != null ? discipline.getName() : "null") +
                ", classroom=" + (classroom != null ? classroom.getNumber() : "null") +
                '}';
    }
}