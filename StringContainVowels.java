package Project1;

public class StringContainVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(StringContainVowels("BBTRD"));
		System.out.println(StringContainVowels("SADHANA"));
		

	}
	public static boolean StringContainVowels(String input) {
		return input.toLowerCase().matches(".*[aeiou].*");
	}

}
