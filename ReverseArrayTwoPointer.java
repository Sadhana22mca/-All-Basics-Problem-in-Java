package Project1;
import java.util.*;

public class ReverseArrayTwoPointer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	        Scanner sc = new Scanner(System.in);
	        System.out.print("enter the number of element:");
	        int n = sc.nextInt();
	        
	        int arr[] = new int[n];
	        System.out.print("enter " + n + " element:");
	        for(int i =0; i <n; i++) {
	        	
	       
	        arr[i] = sc.nextInt();
	        }
	        /*
	         
	        int left =0, right = n-1;
	        while(left < right) {
	        	int temp = arr[left];
	        	arr[left] = arr[right];
	        	arr[right] = temp;
	        	left ++;
	        	right --;
	        }
	        System.out.print("Reverse number:");
	        for(int num : arr) {
	        	System.out.print(num + " ");
	        }
	        sc.close();
	        
	         */ 
	        System.out.print("Reverse number:");
	        for(int i = n-1; i>=0; i--) {
	        	System.out.print(arr[i] + " ");
	        }
	}

}
