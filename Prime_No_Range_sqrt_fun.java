package Project1;
import java.lang.Math;

public class Prime_No_Range_sqrt_fun {

	public static void main(String[] args) {
		
		int i,j;
		boolean isPrime=true;
		for(i=100;i<=200;i++) {
			int sqrt=(int) Math.sqrt(i);
			for(j=2;j<=sqrt;j++) {
				if(i%j==0) {
					isPrime=false;
					break;
				}
			}
			if(isPrime) System.out.print(" "+i+ " " );
			isPrime=true;
		}
}
}