package service;

import model.Student;
import exception.StudentNotFoundException;
import exception.InvalidDataException;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {

    private List<Student> students = new ArrayList<>();
    public void load(String fileName) throws InvalidDataException, IOException {
        List<Student> loaded = FileService.loadFromFile(fileName);

        students.clear();
        for (Student s : loaded) {
            if (students.stream().noneMatch(st -> st.getId() == s.getId())) {
                students.add(s);
            }
        }
    }

    public void addStudent(Student s) throws InvalidDataException {
        for (Student st : students) {
            if (st.getId() == s.getId()) {
                throw new InvalidDataException(
                        "Student ID " + s.getId() + " already exists");
            }
        }
        students.add(s);
    }
    public void save(String fileName) throws IOException {
        FileService.saveToFile(fileName, students);
    }

    public void removeStudent(int id) throws StudentNotFoundException {
        students.remove(searchById(id));
    }

    public Student searchById(int id) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student ID " + id + " not found"));
    }

    public void showAll() {
        students.forEach(System.out::println);
    }

    public void reports() {

        int topMark = students.stream()
                .filter(s -> s.getMarks() >= 80)
                .mapToInt(Student::getMarks)
                .max()
                .orElse(0);

        System.out.println("Top highest mark (>=80): " + topMark);

        students.stream()
                .filter(s -> s.getMarks() >= 80)
                .forEach(System.out::println);

        double avg = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);

        System.out.println("Average Marks: " + avg);

        System.out.println("Student count per grade:");
        students.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getGrade().getGrade(),
                        Collectors.counting()))
                .forEach((g, c) ->
                        System.out.println("Grade " + g + " : " + c));
    }
}
