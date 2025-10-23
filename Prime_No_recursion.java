package Project1;
import java.util.Scanner;

public class Prime_No_recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Enter start number: ");
	        int start = sc.nextInt();
	        
	        System.out.print("Enter end number: ");
	        int end = sc.nextInt();
	        
	        sc.close();
	        
	        printPrimesInRange(start, end);
	    }

	    // Method to check if a number is prime
	    public static boolean isPrime(int num) {
	        if (num <= 1) {
	            return false;
	        }
	        for (int i = 2; i * i <= num; i++) {
	            if (num % i == 0) {
	                return false;
	            }
	        }
	        return true;
	    }

	    // Method to print prime numbers in a given range
	    public static void printPrimesInRange(int start, int end) {
	        if (start > end) {
	           // System.out.println("Invalid range");
	            return;
	        }
	        if (start <= end) {
	            if (isPrime(start)) {
	                System.out.print(start + " ");
	            }
	            printPrimesInRange(start + 1, end);
	        }
	    
	}

}
