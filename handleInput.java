package main;
import java.util.Scanner;

public class handleInput {
	private Scanner scanner = new Scanner(System.in);

    public int getNumberOfStudents() {
        int num;
        do {
            System.out.print("Enter number of students (max 10): ");
            num = scanner.nextInt();
        } while (num < 1 || num > 10);
        return num;
    }

    public Student getStudentData() {
        System.out.print("Enter student name: ");
        String name = scanner.next();
        int[] marks = new int[3];
        String[] subjects = {"Math", "Science", "English"};
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for " + subjects[i] + ": ");
            marks[i] = scanner.nextInt();
        }
        return new Student(name, marks);
    }

    public boolean repeatProcess() {
        System.out.print("Do you want to analyse another class? (y/n): ");
        char choice = scanner.next().charAt(0);
        return choice == 'y' || choice == 'Y';
    }}



