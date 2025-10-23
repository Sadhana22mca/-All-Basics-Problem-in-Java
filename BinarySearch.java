package Project1;

import java.util.Scanner;

public class BinarySearch {
	
	public static int binarySearch(int[] arr, int target) {
		
		int start = 0;
		int end = arr.length - 1;
		
		while(start <= end) {
			int mid = (start + end) /2;
			
			if(target > arr[mid]) {
				start = mid + 1;
			}
			if( target < arr[mid]) {
				end = mid - 1;
			}
			if(target == arr[mid]) {
				return mid;
			}
			
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		int[] array = {2, 6, 8, 10, 12, 14, 16};
		int target = 16;
		int result = binarySearch(array, target);
		if(result == -1) {
			System.out.println("element is not found:");
		}
		else{
			System.out.println("element found at index : " + result);
			
			
		}
		*/
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the numner of elemnt in array:");
		
		int size = sc.nextInt();
		
		int[] array = new int[size];
		System.out.print("enter " + size + " sorted elemt:");
		for(int i = 0; i< size; i++) {
			array[i] = sc.nextInt();
		}
		System.out.print("enter the target elemt:");
		int target = sc.nextInt();
		
		int result = binarySearch(array, target);
		if(result == -1) {
			System.out.println("element is not found:");
		}
		else{
			System.out.println("element found at index : " + result);
			
			
		}

	}

}
