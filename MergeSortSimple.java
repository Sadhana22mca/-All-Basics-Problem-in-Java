package Project1;

import java.util.Scanner;

public class MergeSortSimple {
	public static void mergeSort(int[] arr, int start, int end) {
		if(start >= end) {
			return;
		}
		int mid = start + (end - start) / 2;
		mergeSort(arr, start, mid);
		mergeSort(arr, mid+1, end);
		merge(arr, start, mid, end);
	}
	
	public static void merge(int[] arr, int start, int mid, int end) {
		int[] temp = new int[end - start +1];
		int i = start, j = mid+1, k=0;
		
		while(i <= mid && j <= end) {
			if(arr[i] < arr[j]) temp[k++]= arr[i++];
			else temp[k++] = arr[j++];
			
		}  
		while(i <= mid) temp[k++] = arr[i++];
		while(j <= end) temp[k++] = arr[j++];
		
		for(int x =0; x< temp.length; x++) {
			arr[start + x] = temp[x];
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*
		int[] arr = {6, 3, 9, 5, 2, 8};
		mergeSort(arr, 0, arr.length - 1);
		for(int num: arr) {
			System.out.print(num + " ");
		}
		*/
		
		 Scanner sc = new Scanner(System.in);

	        // Take input from the user
	        System.out.print("Enter the number of elements: ");
	        int n = sc.nextInt();
	        int[] arr = new int[n];

	        System.out.println("Enter " + n + " elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Call merge sort
	        mergeSort(arr, 0, arr.length - 1);

	        // Print sorted array
	        System.out.println("Sorted array:");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }

	        sc.close();
	    }

	}

