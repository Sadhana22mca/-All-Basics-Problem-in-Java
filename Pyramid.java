package Project1;

public class Pyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int row = 9;
		for(int i=1; i<= row; i++) {
			for(int j=1; j<= row -i; j++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(j +" ");
				//System.out.print("* ");
				//System.out.print(i +" ");
				
			}
			
		System.out.println();
		}
	}

}
