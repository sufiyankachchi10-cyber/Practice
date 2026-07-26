package Inheritance;

public class Mainchild2or3 {
	public static void main(String[]args) {
		System.out.println("---- Using object of child2----");
		Child2 obj1 = new Child2();
		obj1.c2();
		obj1.p2();
		
		System.out.println("\n ---- Using object of Child3----");
		Child3 obj2 = new Child3();
		obj2.c3();
		obj2.p2();
	}
}
