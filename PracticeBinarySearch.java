package Project1;

import java.util.Scanner;

public class PracticeBinarySearch {
	public static int BinarySearchElement(int [] arr, int target){
        int start =0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = (start + end) /2;

            if(target > arr[mid]){
            	start = mid +1;
            }
            if(target <= arr[mid]){
                end =  mid - 1;
            }
            if(target == arr[mid]){
                return mid;
            }
        }
        return -1;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("enter the size for the Binary Search:");
        int size = sc.nextInt();
        int number[] = new int[size];
        System.out.println("enter the element:");
        for(int i =0; i < size; i++){
            number[i] = sc.nextInt();
        }
        System.out.println("enter the target value:");
        int target = sc.nextInt();

        int result = BinarySearchElement(number, target);

        if(result == -1){
            System.out.println("index value is not found:");

        }
        else{
            System.out.println("index value is found at :" + result);
        }

        sc.close();

	}

}
