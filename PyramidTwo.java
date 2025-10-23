package Project1;

public class PyramidTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		    
		        int rows = 9; // Total number of rows in the pattern

		        // Loop for each row
		        for (int i = rows; i >= 1; i--) {
		            // Print leading spaces
		            for (int j = rows; j > i; j--) {
		                System.out.print("  "); // Two spaces for better alignment
		            }

		            // Print ascending numbers
		            for (int j = i; j <= rows; j++) {
		                System.out.print(j + " ");
		            }

		            // Print descending numbers
		            for (int j = rows - 1; j >= i; j--) {
		                System.out.print(j + " ");
		            }

		            // Move to the next line after printing each row
		            System.out.println();
		        }
		    }
		
}
