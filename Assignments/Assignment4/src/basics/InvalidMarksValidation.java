package basics;

public class InvalidMarksValidation {
		public static void main(String[]args) {
			int marks = -56;
			try {
				 // condition
			if(marks<0 || marks>100) {
				// exception
				throw new InvalidAgeExp ("Invalid Marks!");
				
			}

			// normal flow
			System.out.println("Marks Saved Successfully!");

			 }
			    catch( Exception  ob) {
			    	
			    	ob.printStackTrace();
			    }

				}	
	}
	class InvalidMarksExp extends RuntimeException{
		
		public InvalidMarksExp(String msg) {
			super(msg);
			
		}
		
		
		
		
	}

