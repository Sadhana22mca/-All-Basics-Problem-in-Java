package Project1;
import java.util.*;
public class ArraySort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Integer[] arr = {3,2,5,7,1};
		Arrays.sort(arr, Collections.reverseOrder());
		System.out.print("sorted array:");
		for(int num : arr) {
			System.out.print(num + " ");
		}
		
		
		/*
		 
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of element:");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.print("Enter" + n+ " element:");
		for(int i =0; i< n; i++) {
		arr[i] = sc.nextInt();
		
		}
		boolean increment = true;
		
		boolean decresing = true;
		
		for(int i =1; i <n; i ++) {
			if(arr[i] < arr[i-1]) {
				increment = false;
				
			}
			if (arr[i] > arr[i-1]) {
				decresing = false;
			}
			
			
			
		}
		if(increment) {
			System.out.print("entered element is in incresing order:");
		}
		else if(decresing) {
			System.out.print("entered element is in decresing order:");
		}
		else {
			
		System.out.print("entered element is not in sorted  order:");
		}
		 
		 */
	}
		
	}


