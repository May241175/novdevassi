import model.Student;
import model.Grade;
import service.StudentService;
import exception.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        String file = "students.txt";

        try {
            service.load(file);
            System.out.println("Students loaded successfully.");
        } catch (Exception e) {
            System.out.println("Load error: " + e.getMessage());
        }

        while (true) {
            System.out.println("""
            1.Add 2.Remove  3.Search
            4.Show  5.Reports 6.Save 0.Exit
            """);
            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();
            try {
                switch (ch) {
                    case 1 -> {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        System.out.print("Marks: ");
                        int marks = sc.nextInt();
                        System.out.print("Grade: ");
                        int g = sc.nextInt();
                        service.addStudent(new Student(id, name, age, marks, new Grade(g))
                        );
                    }
                    case 2 -> {
                        System.out.print("ID: ");
                        service.removeStudent(sc.nextInt());
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        System.out.println(service.searchById(sc.nextInt()));
                    }
                    case 4 -> service.showAll();
                    case 5 -> service.reports();
                    case 6 -> service.save(file);
                    case 0 -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
