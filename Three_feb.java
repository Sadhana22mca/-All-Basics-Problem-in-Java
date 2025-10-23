package Project1;
import java.util.Scanner;

public class Three_feb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the term number(n):");
		 int n= sc.nextInt();
		 
		 System.out.println("The " + n + "th term is :" + FindNthTerm(n));

	}
	public static int FindNthTerm(int n) {
		if(n==1 || n==2 || n==3) {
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
