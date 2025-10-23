package Project1;

public class MoveNonZeroElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[] = {0, 1, 0, 3, 12};
		 int index = 0;
		 
		 for(int i = 0; i <arr.length; i++){
			 if(arr[i] != 0) {
				 arr[index] = arr[i];
				 index ++;
			 }
			 //step 2; to fill all empty places in last with zeros
			 
			 while(index < arr.length) {
				 arr[index] = 0;
				 arr[index] ++;
				 
			 }
			 for(int num : arr) {
				 System.out.print(num + " ");
				 
			 }
			 
		 }

	}

}
