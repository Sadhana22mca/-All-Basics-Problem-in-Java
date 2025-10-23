package Project1;

public class StringPalindrome {
	
	public static boolean isPlaindrome(String str) {
		int left = 0;
		int right = str.length()-1;
		while(left < right) {
			if(str.charAt(left) != str.charAt(right)) {
				return false;
			}
			left ++;
			right --;
			
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "malayalam";
		if(isPlaindrome(input)) {
			System.out.println(input + " is palindrome:");
		}
		else {
			System.out.print(input + " is not palindrome:");
		}
	}

}
