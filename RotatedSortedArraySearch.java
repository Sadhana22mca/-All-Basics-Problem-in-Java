package Project1;

import java.util.Scanner;

public class RotatedSortedArraySearch {
	public static int sortedElement(int[] arr, int target) {
		int start =0, end = arr.length -1;
		while(start <= end) {
			int mid = start + (end - start)/ 2;
			if(arr[mid] == target) {
				return mid;
			}
			if(arr[start] <= arr[mid]) {
				if(target >= arr[start] && target < arr[mid]) {
					end = mid - 1;
					
				}
				else {
					start = mid + 1;
				}
			}
			else {
				if(target > arr[mid] && target <= arr[end]) {
					start = mid + 1;
				}
				else {
					end = mid - 1;
				}
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("enter the size of array:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		System.out.print("enter the" + size + "element:");
		for(int i =0; i < size; i++) {
			arr[i] = sc.nextInt();
			
			
		}
		System.out.print("enter the target:");
		int target = sc.nextInt();
		
		int index = sortedElement(arr, target);
		
		if(index == -1) {
			System.out.print("element is not found:");
			
			}
		else {
			System.out.print("element is found at index:" + index);
		}
		

	}

}
