package Project1;

public class StringImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String originalValue ="Hello";
		System.out.println("original value :" + originalValue);
		System.out.println("original value of hashCode :" + originalValue.hashCode());
		
		String modifyString = originalValue.concat(" World");
		System.out.println("modify value is :" + modifyString);
		System.out.println("modify vaue of hashCode is :" + modifyString.hashCode());
		
		System.out.println("original string :" + originalValue);
		System.out.println("original string hashcode is :" + originalValue.hashCode());
		
	}

}
