package Project1;
import java.util.Scanner;

public class Palindrom_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int r, sum=0, temp;
		System.out.print("enetr your number:");
		int n= sc.nextInt();
		//n=171;
		sc.close();
		temp=n;
		while(n>0) {
			r=n%10;
			sum=(sum*10)+r;
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("plaindrom number");
			
		}
		else{
			System.out.println("Not Palindrom number");
		}
		

	}

}
