package service;

import model.Student;
import model.Grade;
import exception.InvalidDataException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {

    public static List<Student> loadFromFile(String fileName)
            throws IOException, InvalidDataException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 5)
                    throw new InvalidDataException("Invalid file format");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                int marks = Integer.parseInt(data[3]);
                int gradeNo = Integer.parseInt(data[4]);
                students.add(
                        new Student(id, name, age, marks, new Grade(gradeNo))
                );
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return students;
    }
    public static void saveToFile(String fileName, List<Student> students){

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : students) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
        catch (IOException e) {
        System.out.println("Error writing file: " + e.getMessage());

    }
}
}