package Project1;


 class Animal{
	 public void eat() {
		 System.out.println("Animal eat meat:");
	 }
	
}
 class Dog extends Animal{
	 public void bark() {
		 System.out.println("Dog barks in night:");
	 }
	 @Override
	 
	 public void eat() {
		 System.out.println("Dog eat dog food:");
	 }
	 
 }
public class ShowInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d= new Dog();
		d.eat();
		d.bark();
		Animal A= new Animal();
		A.eat();
	}

}
