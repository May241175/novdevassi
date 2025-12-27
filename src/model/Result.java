package model;

public class Result {
    private int total;
    private double average;
    private Grade grade;



    public Result(int total, double average, Grade grade) {
        this.total = total;
        this.average = average;
        this.grade = grade;
    }

    public int getTotal() { return total; }
    public double getAverage() { return average; }
    public Grade getGrade() { return grade; }
}
