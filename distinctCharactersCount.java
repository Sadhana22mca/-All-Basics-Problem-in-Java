package Project1;

import java.util.HashMap;

public class distinctCharactersCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "Sadhana Welcome to the world of coding"; //This will observe the upercase and lowercase
		HashMap<Character, Integer> hashCount = new HashMap<>();
		
		for(char c: input.toCharArray()) {
			
			if(c != ' ') {
				hashCount.put(c, hashCount.getOrDefault(c, 0) +1);
			}
			
		}
		System.out.println("count of character is:" + hashCount);

	}

}
