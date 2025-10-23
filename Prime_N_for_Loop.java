package Project1;
import java.util.Scanner;
public class Prime_N_for_Loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter you number:");
		int n= sc.nextInt();
		//int n=14;
		int count=0;
		if(n<=1) {
			System.out.println("Not prime number");
			return;
		}
		for(int j=1; j<=n/2;j++) {
			if(n%j==0) {
				count++;
			}
		}
		if(count>1) {
			System.out.println("Not prime number");
			
		}
		else {
			System.out.println("prime number");
		}

	}

}
