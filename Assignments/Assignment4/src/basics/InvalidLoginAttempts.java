package basics;
public class InvalidLoginAttempts {
	
	public static void main(String[]args) {
		String username = "Shravani";
		String password = "4444";
		int attempts=3;
		
		try {
			 // condition
		if(attempts >= 3) {
			// exception
			throw new InvalidAgeExp ("Account Locked!");
			
		}
   if (username.equals(username)&& password.equals(password)) {
	// normal flow
		System.out.println("Access Granted!");
		attempts= 0;
}
   else {
	   attempts++;
	   System.out.println("Invalid credentials. attempts :"+attempts);
   }
		}
		    catch( Exception  ob) {
		    	
		    	ob.printStackTrace();
		    
		}
	}
}
class LoginAttemptExceededExp extends RuntimeException{
	
	public LoginAttemptExceededExp (String msg) {
		super(msg);
		
	}
	
	
	
	
}