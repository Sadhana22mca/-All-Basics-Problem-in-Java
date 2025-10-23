package Project1;
import java.util.*;

public class ArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the number of element:");
		int n = sc.nextInt();
		
		int sum =0;
		int arr[] = new int[n];
		
		System.out.print("Enter" + n + " element");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
			sum = sum+ arr[i];
			
			
		}
		System.out.print("sum of all element is: " + sum);
		
	}

}
