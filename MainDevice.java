package Inheritance;

public class MainDevice {
	public static void main(String[]args) {
		
		Mobile m = new Mobile();
	   m.powerOn();
	   m.call();
	   
	   
	   Laptop l = new Laptop();
	   l.powerOn();
	   l.work();
	}

}
