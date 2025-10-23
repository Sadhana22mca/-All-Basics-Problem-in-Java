package Project1;

import java.util.Scanner;

public class VowelConsonantsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the string:");
		
		String input = sc.nextLine().toLowerCase();
		
		int  Vowel = 0 , consonants =0;
		
		for(char c : input.toCharArray()) {
			if(c >= 'a' && c <= 'z') {
				if("aeiou".contains(c + "")) {
					Vowel++;
					
				}
				else{
					consonants++;
				}
				
			}
			
		}
		System.out.print("Vowel is:" + Vowel);
		System.out.print("Consonant is: " + consonants);
		sc.close();
	}

}
