package Static;

public class Outer {
	static class Inner{
		void show() {
			System.out.println("Inside Static nested class");
		}
	}
	public static void main(String[] args) {
		Outer.Inner obj = new Outer.Inner();
		obj.show();
	}

}
