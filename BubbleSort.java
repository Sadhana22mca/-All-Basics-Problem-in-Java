package Project1;

import java.util.Scanner;

public class BubbleSort {
	public static void bubbleSort(int[] arr) {
		int n = arr.length;
		for(int i = 0; i< n-1; i++) {
			for(int j =0; j< n-i-1; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("enter the number of elemnt:");
		int size = sc.nextInt();
		
		int[] array =new int[size];
		System.out.print("enter " + size + " elent:");
		
		for(int i =0; i<size; i++) {
			array[i] = sc.nextInt();
			
		}
		bubbleSort(array);
		
		System.out.println("sorted array:");
		
		for(int num : array) {
			System.out.println(num );
		}
	}

}
