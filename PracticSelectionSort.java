package Project1;
import java.util.Scanner;

public class PracticSelectionSort {
	public static void selctionSort(int[] arr) {
		
		int n = arr.length;
		
		for(int i = 0; i < n - 1; i++) {
			
			int midIndex = i;
			
			for(int j = i + 1; j < n; j++) {
				if(arr[j] < arr[midIndex]) {
					midIndex = j;
				}
			}
		
		//Swap
		int temp = arr[midIndex];
		arr[midIndex] = arr[i];
		arr[i] = temp;
		
		
	}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the sixe for the array:");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.print("enter the element:");
		for(int i =0; i<size; i++) {
			arr[i] = sc.nextInt();
			
		}
		
		selctionSort(arr);
		System.out.print("Sorted Array:");
		for(int num : arr) {
			System.out.print(num + " ");
		
		}
		
		
		/*
		  int arr[] = {29, 10, 14, 37, 13};
		 
		selctionSort(arr);
		System.out.print("Sorted Array:");
		for(int num : arr) {
			System.out.print(num + " ");
		}
		
	*/
		
	}

	}

