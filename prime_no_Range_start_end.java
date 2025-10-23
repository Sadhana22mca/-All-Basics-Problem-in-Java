package Project1;
import java.util.Scanner;

import java.lang.Math;

public class prime_no_Range_start_end {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		System.out.print("enter start number:");
		int start=sc.nextInt();
		
		System.out.print("enter end number:");
		int end=sc.nextInt();
		
		sc.close();
		boolean isPrime= true;
		for(int i=start;i<=end;i++) {
			//isPrime=true;
			int sqrt=(int) Math.sqrt(i);
			for(int j=2;j<=sqrt;j++) {
				if(i%j==0) {
					isPrime=false;
				}
			}
			if(isPrime) System.out.print(" "+i+" ");
			isPrime=true;
		}

		
		       
		    }
		}


