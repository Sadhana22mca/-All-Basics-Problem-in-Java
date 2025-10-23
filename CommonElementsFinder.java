package Project1;

import java.util.ArrayList;
import java.util.Scanner;

public class CommonElementsFinder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size for the first array:");
        int n1 = sc.nextInt();

        int[] arry1 = new int[n1];
        System.out.println("enter the element for the first array:");
        for(int i =0; i < n1; i++){
            arry1[i] = sc.nextInt();
        }

        System.out.println("enter the size for the 2nd array element:");
        
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("enter the element for the 2nd element:");
        for(int i =0; i<n2; i++){
            arr2[i] = sc.nextInt();

        }
        
        ArrayList<Integer> CommanElement = new ArrayList<>();
        for(int i = 0; i < n1; i++){
            for(int j=0; j< n2; j++){
                if(arry1[i] == arr2[j] && !CommanElement.contains(arry1[i])){
                    CommanElement.add(arry1[i]);
                }
            }
        }
        System.out.println("Common Elements are: " + CommanElement);
        sc.close();

    }


}
