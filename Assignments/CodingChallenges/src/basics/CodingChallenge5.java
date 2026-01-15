//Given an array of integers representing performance scores 
// write a java program to find the second largest number in the array 

package basics;

import java.util.Scanner;

public class CodingChallenge5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//input size of array
		int n = sc.nextInt();
		int[] arr = new int[n];

		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int i = 0; i < n; i++) {
			if(arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr [i] >= secondLargest && arr[i] <= largest) {
				secondLargest = arr[i];
			}
			}
		System.out.println("Second Largest : " + secondLargest);
		sc.close();

	}

}
