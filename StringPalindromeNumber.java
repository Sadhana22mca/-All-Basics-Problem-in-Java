package Project1;

import java.util.Scanner;

public class StringPalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.println("enter the string for check the palindrom number:");
		        String input = sc.nextLine();

		        String reverseString = new StringBuilder(input).reverse().toString();
		        if(input.equals(reverseString)){
		            System.out.println(input + " is a palindrom:");

		        }
		        else{
		            System.out.println(input + " is NOT  a plaindrome:");
		            sc.close();
		        }

		    }
		

}
