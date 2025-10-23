package Project1;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {12, 13, 1, 10, 10, 34};
		int n = arr.length;
		
		System.out.println("original Array:");
		for(int i = 0; i<n; i++) {
			System.out.print(arr[i] + " ");
		}
		 System.out.println(); // For line break
		 
		 System.out.println("Reverse Array:"); 
		for(int i = n - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}

}
