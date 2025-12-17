package model;

public class Student extends Person {

    private int marks;
    private Grade grade;

    public Student(int id, String name, int age, int marks, Grade grade) {
        super(id, name, age);
        this.marks = marks;
        this.grade = grade;
    }

    public int getMarks() {
        return marks;
    }

    public Grade getGrade() {
        return grade;
    }

    public String toFileString() {
        return id + "," + name + "," + age + "," + marks + "," + grade.getGrade();
    }

    @Override
    public String toString() {
        return "ID=" + id +
                ", Name=" + name +
                ", Age=" + age +
                ", Marks=" + marks +
                ", Grade=" + grade.getGrade();
    }
}
