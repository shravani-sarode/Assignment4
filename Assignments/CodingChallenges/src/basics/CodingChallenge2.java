//You are given an array of integers representing daily sales counts.
// Write a Java program to count how many values are even numbers.

package basics;
import java.util.Scanner;

public class CodingChallenge2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read number of element
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		// read array element
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int evenCount = 0;
		
		for(int i = 1; i < n; i++) {
			if(arr[i] % 2 == 0) {
				evenCount++;
			}
		}
		// Print count of even numbers
		 System.out.println("Even Count: " + evenCount);

	        sc.close();
	}

}
