package Project1;
import java.util.Scanner;

public class Armstrong_no_user_input {

    public static void main(String[] args) {
       
    	/*
    	Scanner sc = new Scanner(System.in);
        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();
        System.out.println("Armstrong numbers between " + start + " and " + end + ":");

        for (int num = start; num <= end; num++) {
            if (isArmstronge(num)) {
                System.out.println(num);
            }
        }

    }

    public static boolean isArmstronge(int num) {
        int digNum = num;
        int NumberOfDigits = String.valueOf(num).length();
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, NumberOfDigits);
            num = num / 10;
        }

        return sum == digNum;
        
        */
    	Scanner sc = new Scanner(System.in);

        System.err.print("Enter the starting value:");
        int start = sc.nextInt();

        System.err.print("enter the ending number:");
         int end = sc.nextInt();

         System.out.println("Armstrong number between " + start + "to"  + end);

         for(int i =start; i <= end; i++){
            int originalNumber = i;
            int sum=0;

            int number= i;
            while(number != 0){
                int digit = number % 10;
                sum += digit * digit * digit;
                number = number / 10;
            }
            if(sum == originalNumber){
                System.out.println(originalNumber + "is a armstong number");
    
             }
         }
         sc.close();
    }
}
