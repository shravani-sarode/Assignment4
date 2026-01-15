package basics;

import java.util.Scanner;

public class MinimumBalanceRule {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Amount");
		int amount = sc.nextInt();
		
		int balance = 2000;
		int minimumBalance = 1000;
		
		try {
			if(amount> (balance - minimumBalance)) {
				throw new MinimumBalance("No funds!");
			}

			System.out.println(amount +"Is Successful withdraw");
			
			balance -= amount;
			System.out.println("Available Balance: "+balance);
		}
		
		catch (MinimumBalance min) {
			min.printStackTrace();
		}
		sc.close();
		
	}
}
		class MinimumBalance extends RuntimeException{
			public  MinimumBalance(String msg) {
				super(msg);
			}
			

	}