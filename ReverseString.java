package Project1;

import java.util.Scanner;

//import java.util.Stack;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Scanner sc = new Scanner(System.in);
		
		
		System.out.println("enter string to reverse:");
		
		String original = sc.next();
		String reverse =" ";
		for(int i = original.length()-1; i>=0; i--) {
			reverse+= original.charAt(i);  //method in Java is used to get the character at a specific position in a string. It returns the character at the given index, where the index starts from 0.
			
		}
		System.out.print("Reverse number:"  + reverse);
	}
}
*/

	/*	//Reverse the sting using stack
		
		Stack<Character> stack = new Stack<>();//initialization of stack
		
		for(char c: original.toCharArray())             //original.toCharArray() converts the string into a character array.
		{
			stack.push(c);
		}
		
		StringBuilder reverse = new StringBuilder();
		while(!stack.isEmpty()) {
			reverse.append(stack.pop());
		}
		System.out.print("reverse string:" + reverse.toString());
		
		
	}

}


		*/



       Scanner sc = new Scanner(System.in);
        
        System.out.println("enter number for reverse:");
        int number = sc.nextInt();
        int reversed =0;
        while (number != 0) {
            int digit = number % 10;
            reversed = (reversed * 10) + digit;
            number = number / 10;
            
        }
        System.out.println("Reverse number is: " + reversed);
        sc.close();
    }
    
    
}
