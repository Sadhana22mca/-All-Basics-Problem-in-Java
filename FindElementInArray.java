package Project1;
import java.util.Scanner;

public class FindElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter the size of element:");
		
		int size = sc.nextInt();
		int[] array= new int[size];
		
		System.out.println("Enter the Element:");
		for(int i=0; i< size; i++) {
			array[i]= sc.nextInt();
			
		}
		 System.out.println("Enter element for search:");
		 int searchElement = sc.nextInt();
		 boolean found= false;
		 
		 for(int i=0; i<= array.length; i++) {
			 if(array[i] == searchElement) {
				 System.out.println("Element is found on index:" + i);
				 found = true;
				 break;
			 }
		 }
		 if(!found) {
			 System.out.println("Element is not found in array List:" );
			 
		 }
	}

}
