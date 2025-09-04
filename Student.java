public class Student {
    private int id;
    private String name;
    private String rollno;
    private String course;
    private int marks;

    public Student() {}

    public Student(String name, String rollno, String course, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.course = course;
        this.marks = marks;
    }

    public Student(int id, String name, String rollno, String course, int marks) {
        this.id = id;
        this.name = name;
        this.rollno = rollno;
        this.course = course;
        this.marks = marks;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollno() { return rollno; }
    public void setRollno(String rollno) { this.rollno = rollno; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    @Override
    public String toString() {
        return id + "\t" + name + "\t" + rollno + "\t" + course + "\t" + marks;
    }
}
