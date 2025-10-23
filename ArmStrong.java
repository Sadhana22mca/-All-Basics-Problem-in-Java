package Project1;

public class ArmStrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for(int num= 1; num <= 1000; num++) {
			if(isArmstrong(num)) {
				System.out.println(num);
			}
		}
	}
		public static boolean isArmstrong(int num) {
			int originalNum=num;
			int numberOfDigits = String.valueOf(num).length();
			int sum = 0;
			while(num > 0) {
				int digit = num%10;
				 sum += Math.pow(digit, numberOfDigits);
			        num /= 10; 
			}
			return sum==originalNum; 
		}
}