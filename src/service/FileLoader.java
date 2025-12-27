package service;

import model.Student;
import model.Result;
import exception.InvalidMarkException;

import java.io.*;
import java.util.*;

public class FileLoader {


    public static List<Student> loadStudents(String file) {

        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length < 3) {
                    System.out.println("Invalid format: " + line);
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];

                List<Integer> marks = new ArrayList<>();
                for (int i = 2; i < data.length; i++) {
                    int mark = Integer.parseInt(data[i]);
                    if (mark < 0 || mark > 100)
                        throw new InvalidMarkException("Invalid mark: " + mark);
                    marks.add(mark);
                }

                students.add(new Student(id, name, marks));
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + file);
        } catch (InvalidMarkException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        return students;
    }

    public static void writeResults(Map<Student, Result> map, String file) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {

            for (Map.Entry<Student, Result> e : map.entrySet()) {
                pw.println(
                        e.getKey().getName() +
                                " | Total: " + e.getValue().getTotal() +
                                " | Avg: " + String.format("%.1f", e.getValue().getAverage()) +
                                " | Grade: " + e.getValue().getGrade()
                );
            }

            System.out.println("\nResults saved to " + file);

        } catch (IOException e) {
            System.out.println("Error writing results file");
        }
    }
}
