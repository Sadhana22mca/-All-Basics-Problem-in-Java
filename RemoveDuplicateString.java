package Project1;
import java.util.Scanner;

public class RemoveDuplicateString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string:");
		String input = sc.nextLine();
		
		String result = DuplicateValue(input);
		System.out.print("String after removal duplication is:" + result);
		sc.close();

	}


public static String DuplicateValue(String str) {
	String result ="";
	for(char c: str.toCharArray()) {
		if(!result.contains(c + "")) {
			result+=c;
		}
	}
	return result;
}
}