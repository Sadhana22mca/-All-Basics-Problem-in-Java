package Project1;

public class Prime_N_while_loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int n=19;
		if(n<=1) {
			System.out.println("Not prime number");
			return;
		}
		int count=0;
		int i=1;
		while(i<=n/2) {
			if(n%i==0) {
				count ++;
			}
			i++;
		}
		if(count >1) {
			System.out.println("Not prime");
			
		}
		else {
		System.out.println("Prime number");
		

	}
	
		

}
}
