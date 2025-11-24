package interfaces;
import main.Student;

public interface Analyser {
	    double calculateAverage(int[] marks);
	    char determineGrade(double average);
	    void displayStudentResult(Student student);
}
