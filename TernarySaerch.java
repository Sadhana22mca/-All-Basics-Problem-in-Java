package Project1;

public class TernarySaerch {
	
	    // Ternary Search function
	    public static int ternarySearch(int[] arr, int target, int start, int end) {
	        while (start <= end) {
	            int mid1 = start + (end - start) / 3; // First mid-point
	            int mid2 = end - (end - start) / 3;   // Second mid-point

	            // Check if target is at mid1 or mid2
	            if (arr[mid1] == target) {
	                return mid1;
	            }
	            if (arr[mid2] == target) {
	                return mid2;
	            }

	            // Narrow down the search range
	            if (target < arr[mid1]) { // Left part
	                end = mid1 - 1;
	            } else if (target > arr[mid2]) { // Right part
	                start = mid2 + 1;
	            } else { // Middle part
	                start = mid1 + 1;
	                end = mid2 - 1;
	            }
	        }
	        return -1; // Element not found
	    }

	    public static void main(String[] args) {
	        int[] arr = {2, 4, 6, 8, 10, 12, 14, 16, 18}; // Sorted array
	        int target = 4; // Element to find
	        
	        // Call ternarySearch and store the result (index or -1)
	        int index = ternarySearch(arr, target, 0, arr.length - 1);

	        // Display the result
	        if (index == -1) {
	            System.out.println("Element not found.");
	        } else {
	            System.out.println("Element found at index: " + index);
	        }
	    }
}
	
