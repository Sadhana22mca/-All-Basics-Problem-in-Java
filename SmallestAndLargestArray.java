package Project1;

import java.util.Scanner;

public class SmallestAndLargestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the Array:");
        int size = sc.nextInt();
        int [] numbers = new int[size];

        System.out.println("enter the " + size + "element:");
        for(int i = 0; i < size; i++ ){
            numbers[i] = sc.nextInt();
        }


        int largest = numbers[0];
        int smallest = numbers[0];
        for( int num : numbers){

            if(num > largest ){
                largest = num;
            }
            if(num < smallest ){
                smallest = num;
            }

        }
        System.out.println("Largest number:" + largest);
        System.out.println("Smallest number: " + smallest);

    
    

	}

}
