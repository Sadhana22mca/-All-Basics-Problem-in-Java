package Project1;
import java.util.Scanner;

public class Palindrom_No_String_input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.print("Enetr your choice:");
		String input = sc.nextLine();
		sc.close();
		
		if(isPalindrome(input)) {
			System.out.println("plaindrom number");
		}
		else{
			System.out.println("not plaindrom number");
		}
	}
		public static boolean isPalindrome(String input) {
			int length= input.length();
			for(int i=0;i<length/2;i++) {
				if(input.charAt(i) != input.charAt(length-i-1)) {
					return false;
				}
				
			}
			return true;
		
	}

}
