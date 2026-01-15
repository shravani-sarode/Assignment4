// A company stores employee salaries in an array write a java program to
//find the highest salary

package basics;
import java.util.Scanner;
public class CodingChallenge3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] salaries = new int[n];
		
		for(int i = 0; i < n; i++) {
			salaries[i] = sc.nextInt();
		}
		int maxSalary = salaries[0];
		
		for(int i = 1; i < n; i++) {
			if(salaries[i] > maxSalary) {
				maxSalary = salaries[i];
			}
		}
		// Print count of even numbers
		 System.out.println("Highest Salary : " + maxSalary);

	        sc.close();
		

	}

}
