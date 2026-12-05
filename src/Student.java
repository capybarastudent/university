public class Student extends Person {
    private String recordBook;

    public Student(String name, String recordBook) {
        super(name);
        this.recordBook = recordBook;
    }

    public String getRecordBook() {
        return recordBook;
    }

    public void setRecordBook(String recordBook) {
        this.recordBook = recordBook;
    }

    @Override
    public String toString() {
        return "Student{name='" + getName() + "', recordBook='" + recordBook + "'}";
    }
}