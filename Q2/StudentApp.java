// StudentApp.java
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {    

        // Prompt user input
        System.out.print("Enter Student ID: ");
        String studentID = scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        // Instantiate StudentRecord object
        StudentRecord student = new StudentRecord(studentID, name, course);

        // Call method to display info
        System.out.println("\nStudent Details:");
        student.displayInfo();

        scanner.close();
        }
    }   
}