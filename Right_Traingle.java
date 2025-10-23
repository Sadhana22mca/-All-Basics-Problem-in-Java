package Project1;

public class Right_Traingle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	
	 left triangle

	 int  row=5;
		for(int i=1; i<=row; i++) {
			
			for(int j =1; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		*/
		
		int row=5;
		/*
		for(int i=0; i<=row; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		*/
		
		/*
		 left triangle
		
		for(int i=0; i<row; i++) {
			
			for(int j=2*(row-i); j>=0; j--) {
				System.out.print(" ");// space must be given otherwise it will show left triangle.
			}
			for(int j=0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		 */
		for(int i= row-1; i>=0; i-- ) {
			for(int j=0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	

}
