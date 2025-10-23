package Project1;
import java.util.Scanner;
public class Three_feb_without_static {
/*
public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter term number(n):");
		int n = sc.nextInt();
		
		Three_feb_without_static TB= new Three_feb_without_static();
		System.out.println("The " + n + "th term is :" + TB.FIndNthTerm(n));
		
	}
	
	public int FIndNthTerm(int n) {
		if(n==1 || n==1 || n==1) {
			return 1;
		}
		int a=1, b=1, c=1;
		int d=0;
	
	for(int i=4; i<=n; i++) {
		d=a+b+c;
		a=b;
		b=c;
		c=d;
	}

	return d;
}
}
*/
	

	    public static void main(String[] args) {
	        // Creating a Scanner object to read input
	        Scanner sc = new Scanner(System.in);
	        
	        // Prompting user for input
	        System.out.print("Enter term number (n): ");
	        int n = sc.nextInt();
	        
	        // Calling the static method findNthTerm
	        System.out.println("The " + n + "th term is: " + Three_feb_without_static.findNthTerm(n));
	        
	        // Closing the scanner
	        sc.close();
	    }

	    // Static method to calculate the nth term
	    public static int findNthTerm(int n) {
	        if (n == 1 || n == 2 || n == 3) {
	            return 1;
	        }
	        
	        int a = 1, b = 1, c = 1;
	        int d = 0;
	        
	        // Calculating the nth term
	        for (int i = 4; i <= n; i++) {
	            d = a + b + c;
	            a = b;
	            b = c;
	            c = d;
	        }
	        
	        return d;
	    }
	}

