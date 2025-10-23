package Project1;

import java.util.Scanner;

public class SelectionSort {
	public static void selectionSort(int[] arr) {
		int n = arr.length;
		
		for(int i = 0; i< n-1; i++) {
			int small = i;
			for(int j = i+1; j < n; j++) {
				if(arr[small] > arr[j]) {
					small = j;
					
				}
			}
				int temp = arr[small];
				arr[small] = arr[i];
				arr[i] = temp;
			
			
		}
	}
// watch: https://youtu.be/PkJIc5tBRUE?si=-qPtzXb2_xskpSgn
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner scanner = new Scanner(System.in);
	        
	        // Take input for the size of the array
	        System.out.print("Enter the number of elements in the array: ");
	        int size = scanner.nextInt();
	        
	        int[] array = new int[size];
	        
	        // Take input for the elements of the array
	        System.out.println("Enter " + size + " elements:");
	        for (int i = 0; i < size; i++) {
	            array[i] = scanner.nextInt();
	        }
	        
	        // Perform selection sort
	        selectionSort(array);
	        
	        // Print the sorted array
	        System.out.println("Sorted array:");
	        for (int num : array) {
	            System.out.print(num + " ");
	        }

	}

}
