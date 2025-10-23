package Project1;

import java.util.Scanner;


public class FindFirstAndLastDuplicateElemnetInBinarySearch {
	

	    // Method to find the first occurrence
	    public static int findFirst(int[] arr, int target) {
	        int start = 0, end = arr.length - 1, result = -1;
	        while (start <= end) {
	            int mid = start + (end - start) / 2;
	            if (arr[mid] == target) {
	                result = mid;      // Store the current index
	                end = mid - 1;     // Move left to find the first occurrence
	            } else if (arr[mid] < target) {
	                start = mid + 1;   // Move right
	            } else {
	                end = mid - 1;     // Move left
	            }
	        }
	        return result;
	    }

	    // Method to find the last occurrence
	    public static int findLast(int[] arr, int target) {
	        int start = 0, end = arr.length - 1, result = -1;
	        while (start <= end) {
	            int mid = start + (end - start) / 2;
	            if (arr[mid] == target) {
	                result = mid;       // Store the current index
	                start = mid + 1;    // Move right to find the last occurrence
	            } else if (arr[mid] < target) {
	                start = mid + 1;    // Move right
	            } else {
	                end = mid - 1;      // Move left
	            }
	        }
	        return result;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the size of the array:");
	        int size = sc.nextInt();
	        int[] arr = new int[size];

	        System.out.println("Enter " + size + " sorted elements:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println("Enter the target value:");
	        int target = sc.nextInt();

	        int firstIndex = findFirst(arr, target);
	        int lastIndex = findLast(arr, target);

	        if (firstIndex == -1) {
	            System.out.println("Element not found.");
	        } else {
	            System.out.println("First occurrence at index: " + firstIndex);
	            System.out.println("Last occurrence at index: " + lastIndex);
	        }

	        sc.close();
	    }
	}



    