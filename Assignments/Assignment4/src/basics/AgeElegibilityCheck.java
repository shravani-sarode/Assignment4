package basics;

public class AgeElegibilityCheck {
	public static void main(String[]args) {
		int age = 40;
		try {
			 // condition
		if(age<21 || age>35) {
			// exception
			throw new InvalidAgeExp ("Registration Failed!");
			
		}

		// normal flow
		System.out.println("Registration Successful!");

		 }
		    catch( Exception  ob) {
		    	
		    	ob.printStackTrace();
		    }

			}	
		
	}

//my exception
class InvalidAgeExp extends RuntimeException{
	
	public InvalidAgeExp(String msg) {
		super(msg);
		
	}
	
	
	
	
}