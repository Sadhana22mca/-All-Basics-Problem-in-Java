package Project1;

import java.util.ArrayList;
import java.util.List;

public class MergedTwoList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		//Add two List
		/*
		List<String> List1 = new ArrayList<>();
		List1.add("Apple");
		List1.add("Banana");
		List1.add("PineApple");
		
		List<String> List2= new ArrayList<>();
		List2.add("WaterMelon");
		List2.add("cherry");
		List2.add("Guava");
		
		List1.addAll(List2);
		System.out.println("Merged List:" + List1);

		*/
		
		//Add 3 list
		
		List<String> List1 = new ArrayList<>();
		List1.add("Apple");
		List1.add("Banana");
		List1.add("PineApple");
		
		List<String> List2= new ArrayList<>();
		List2.add("WaterMelon");
		List2.add("cherry");
		List2.add("Guava");
		
		List<String> list3 = new ArrayList<>();
        list3.add("Grapes");
        list3.add("Melon");
        list3.add("Peach");
        
        List<String>mergedList= new ArrayList<>();
        
        mergedList.addAll(List1);
        mergedList.addAll(List2);
        mergedList.addAll(list3);
        
        System.out.println("Merged List:" + mergedList);
        
	}

}
