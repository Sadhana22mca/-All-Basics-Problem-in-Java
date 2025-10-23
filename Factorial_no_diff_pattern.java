package Project1;
import java.util.Scanner;

public class Factorial_no_diff_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number to calculate the factorial:");
	        int number = sc.nextInt();
	        sc.close();
	        
	        int fact = 1;
	        System.out.print("Factorial of " + number + " is: ");
	        
	        for (int i = number; i > 0; i--) {
	            fact = fact * i;
	            System.out.print(i);
	            if (i > 1) {
	                System.out.print(" * ");
	            }
	        }
	        
	        System.out.println(" = " + fact);
	    }
	}