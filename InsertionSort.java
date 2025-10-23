package Project1;

import java.util.Scanner;

public class InsertionSort {
	public static void insertionSort(int[] arr) {
		int n = arr.length;
		for(int i =1; i< n ; i++) {
			int key = arr[i];
			int j = i-1;
			
			while(j >=0 && arr[j] > key) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j + 1] = key;
		}
	}
		

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("entre the size for the array:");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.print("enter the element:");
		for(int i =0; i< size; i++) {
			arr[i] = sc.nextInt();
		}
		
		insertionSort(arr);
		System.out.print("Array is sorted:");
		for(int num : arr) {
			System.out.print(num + " ");
		}
		sc.close();
		

	}

}
