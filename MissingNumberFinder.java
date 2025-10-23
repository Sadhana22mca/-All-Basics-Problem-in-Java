package Project1;

import java.util.Scanner;

public class MissingNumberFinder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of the element:");
		int n = sc.nextInt();
		
		int[] number = new int[n];
		
		int sum=0;
		
		System.out.println("Enter the element:");
		for(int i =0; i< n; i++) {
			number[i]=sc.nextInt();
			sum+= number[i];
		}
		
		//int exceptedSum= n*(n+1)/2; // does not work like this 
		int exceptedSum = (n + 1) * (n + 2) / 2;
		int missingValue = exceptedSum - sum;
		
		System.out.print("missing value will be:" + missingValue);


	}

}
*/
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter the size of the array element:");
	        int n = sc.nextInt();
	        int[] number = new int[n];
	        
	        int sum =0;
	        System.out.println("Enter the element:");
	        for(int i =0; i< n; i++){
	            number[i] = sc.nextInt();
	            sum = sum + number[i];
	        }
	        int expectedSum = (n + 1) * (n + 2) / 2;

	        int MissingValue = expectedSum - sum;

	        System.out.println("missing value is :" + MissingValue);
	        sc.close();
}
}