package service;

import model.*;
import java.util.concurrent.Callable;

public class StudentTask implements Callable<Result> {

    private Student student;

    public StudentTask(Student student) {
        this.student = student;
    }

    @Override
    public Result call() {

        System.out.println(
                "Processing " + student.getName() +
                        " | Thread: " + Thread.currentThread().getName()
        );

        int total = 0;
        for (int m : student.getMarks()) {
            total += m;
        }

        double avg = total / (double) student.getMarks().size();

        Grade grade;
        if (avg >= 80) grade = Grade.A;
        else if (avg >= 70) grade = Grade.B;
        else if (avg >= 60) grade = Grade.C;
        else if (avg >= 50) grade = Grade.D;
        else grade = Grade.F;

        return new Result(total, avg, grade);
    }
}
