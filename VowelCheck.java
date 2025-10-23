package Project1;

public class VowelCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		     /*
		      String input="my name is Sadhana";
		      
		      String vowel =" ";
		      String consonant ="";
		      
		      input= input.toLowerCase();
		      for(int i=0; i<input.length(); i++) {
		    	  char c= input.charAt(i);
		      
		    	  if(c== 'a' || c=='e' || c=='i' || c=='o' || c=='u') 
		    	  {
		    		  vowel+=c;
		    	  }
		    		  else if(c >='a' && c<='z') {
		    			 consonant+=c; 
		    		  }
			}
		      System.out.println("input string:" + input);
		      System.out.println("Vowel:" + vowel);
		      System.out.println("consonant:" + consonant);
		}
}
		*/
		
		String original = "Sadhana";
		String vowel = " ";
		String conso = " ";
		
		original = original.toLowerCase();
		
		for(int i = 0; i< original.length(); i++) {
			char c= original.charAt(i);
			
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				vowel+= c;
				
			}
			else if(c >='a' && c <= 'z') {
				conso+= c;
			}
		}
		System.out.println("original vowel is:" + original);
		System.out.println("vowel value:" + vowel);
		System.out.println("consonent value:" + conso);
	}
}