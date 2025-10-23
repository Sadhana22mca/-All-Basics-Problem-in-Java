package Project1;

//import java.util.Scanner;

public class OnlyVowelCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	       // String input = sc.nextLine().toLowerCase(); // Convert to lowercase
	        
	        String input = sc.nextLine();
	         input = input.toLowerCase();
	         
	        // Check if the input contains any vowels
	        if (input.contains("a") || input.contains("e") || input.contains("i") || 
	            input.contains("o") || input.contains("u")) {
	            System.out.println("The string contains a vowel.");
	        } else {
	            System.out.println("The string does not contain any vowels.");
	        }

	        sc.close();
	}

}
*/
		// without user input:
		
		//String input = "sky";
		
		String input = "Sadhana";
		input = input.toLowerCase();
		
		if(input.contains("a") || input.contains("e") || input.contains("i") || 
				input.contains("o") || input.contains("u")) {
		
			System.out.println("given string is voewl");
	}
	   else {
		System.out.println("string is not vowel:");
	}
	}
}