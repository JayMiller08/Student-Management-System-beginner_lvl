public class Student {
    private String name;
    private String surname;
    private int age;
    private int studentID;
    private int[] marks;

    private final String[] subjects = {"Programming", "Database Programming", "Software Engineering", "Discrete Structures"};

    public Student( String name, String surname, int age, int studentID, int[] marks ) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.studentID = studentID;
        this.marks = marks;
    }

    //getters
    public String getName() {
        return name;
    }
    public String getSurname() {
        return surname;
    }
    public int getAge() {
        return age;
    }
    public int getStudentID() {
        return studentID;
    }
    public int[] getMarks() {
        return marks;
    }

    public String[] getSubjects() {
        return subjects;
    }

    public double calcAverage() {

        int totalMarks = 0;

        for ( int mark : marks ) {
            totalMarks += mark;
        }
        return (double) totalMarks /marks.length;
    }

    //setters
    public void setName( String name ) {
        this.name = name;
    }
    public void setSurname( String surname ) {
        this.surname = surname;
    }
    public void setAge( int age ) {
        this.age = age;
    }
    public void setStudentID( int studentID ) {
        this.studentID = studentID;
    }
    public void setMarks( int[] marks ) {
        this.marks = marks;
    }

    public String toString() {

        return "Student ID: " + studentID + ", Name: " + name + " " + surname + ", Age: " + age ;
    }

    

}
