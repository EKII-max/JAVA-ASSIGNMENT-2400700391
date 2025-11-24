package main;
import interfaces.Analyser;

public class GradeCalculator implements Analyser{

    @Override
    public double calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum / (double) marks.length;
    }

    @Override
    public char determineGrade(double average) {
        if (average >= 80) return 'A';
        else if (average >= 70) return 'B';
        else if (average >= 60) return 'C';
        else if (average >= 50) return 'D';
        else return 'F';
    }

    @Override
    public void displayStudentResult(Student student) {
        System.out.println("Student: " + student.getName());
        System.out.println("Average: " + student.getAverage());
        System.out.println("Grade: " + student.getGrade());
        System.out.println("-----------------------------");
    }
}


   
    
   
