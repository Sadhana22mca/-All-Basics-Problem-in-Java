package Project1;

import java.util.LinkedList;

public class ReverseLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ll= new LinkedList<>();
		
		
		ll.add(1);
		ll.add(2);
		ll.add(3);
		System.out.println("original Linked List:" + ll);
		
		LinkedList<Integer> lll= new LinkedList<>();
		
		ll.descendingIterator().forEachRemaining(lll::add);
		
		System.out.println("Reversed Linked List:" + lll);
		}
	}


