package Project1;
import java.util.Scanner;

public class Factorial_No {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number to Calculate the factorial:");
		int number = sc.nextInt();
		sc.close();
		int fact=1;
		//int number=5;
		for(int i=1;i<=number;i++) {
			fact=fact*i;
			
		}
		System.out.println("Factorial of " + number + " is : " + fact);
		//System.out.println("Factorial of " + number + " is: " + fact);

	}

}
