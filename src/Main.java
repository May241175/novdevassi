import model.*;
import service.*;

import java.util.*;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        List<Student> students = FileLoader.loadStudents("students.txt");

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        ExecutorService executor = Executors.newFixedThreadPool(3);
        Map<Student, Result> resultMap = new HashMap<>();
        List<Future<Result>> futures = new ArrayList<>();
        for (Student s : students) {
            futures.add(executor.submit(new StudentTask(s)));
        }
        try {
            for (int i = 0; i < students.size(); i++) {
                resultMap.put(students.get(i), futures.get(i).get());
            }
        } catch (Exception e) {
            System.out.println("Error processing students");
        }
        executor.shutdown();
        System.out.println("\nTop Student:");
        resultMap.entrySet().stream()
                .max(Comparator.comparingDouble(e -> e.getValue().getAverage()))
                .ifPresent(e -> System.out.println(e.getKey().getName()));

        System.out.println("\nGrade A Students:");
        resultMap.entrySet().stream()
                .filter(e -> e.getValue().getGrade() == Grade.A)
                .forEach(e -> System.out.println(e.getKey().getName()));

        System.out.println("\nSorted by Average:");
        resultMap.entrySet().stream()
                .sorted(Comparator.comparingDouble(
                        e -> e.getValue().getAverage()))
                .forEach(e ->
                        System.out.println(
                                e.getKey().getName() +
                                        " Avg: " + e.getValue().getAverage()));

        FileLoader.writeResults(resultMap, "results.txt");
    }
}
