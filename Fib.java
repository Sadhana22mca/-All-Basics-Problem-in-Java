package Project1;

import java.util.Scanner;

public class Fib {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("hello");
		
		/*
		int n1=0, n2=1, count=10, n3;
		System.out.print(n1+" "+n2);
		for(int i=2;i<count;i++) {
		n3= n1+n2;
		System.out.print(" "+n3);
		n1=n2;
		n2=n3;
	}
*/
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the numbers of term:");
		int n= sc.nextInt();
		int first=0, second=1;
		for(int i=0; i<n; i++) {
			//System.out.print(first + " ");
			int next=first+second;
			first= second;
			second=next;
			System.out.print(first + " ");
		}

}
}