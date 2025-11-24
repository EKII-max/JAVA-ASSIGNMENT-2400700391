package main;

public class Main {

	public class PerformanceAnalyser {
	    public void displayClassStats(Student[] students) {
	    double total = 0;
	    double highest = Double.MIN_VALUE;
	     double lowest = Double.MAX_VALUE;
	     for (Student s : students) {
	    	 total += s.getAverage();
	    	 if (s.getAverage() > highest) highest = s.getAverage();
	         if (s.getAverage() < lowest) lowest = s.getAverage();
	        }
	     double classAverage = total / students.length;
	        System.out.println("Class Average: " + classAverage);
	        System.out.println("Highest Average: " + highest);
	        System.out.println("Lowest Average: " + lowest);
	    }
	}


}
