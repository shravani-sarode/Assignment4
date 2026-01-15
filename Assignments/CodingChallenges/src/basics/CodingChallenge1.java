//Problem Statement:
// A student has appeared for multiple subjects. You are given an array that stores marks of each subject.
// Write a Java program to calculate the total marks obtained by the student.

package basics;
import java.util.Scanner;

public class CodingChallenge1 {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

		        // Read number of subjects
		        int n = sc.nextInt();

		        int[] marks = new int[n];
		        int total = 0;

		        // Read marks and calculate sum
		        for (int i = 0; i < n; i++) {
		            marks[i] = sc.nextInt();
		            total += marks[i];
		        }

		        // Output total marks
		        System.out.println("Total Marks: " + total);
	}

}
