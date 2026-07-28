package polymorphism1;

public class Data {
	void print(int a) {
		System.out.println("Single Value: " + a);
	}
	
	void print(int[]arr) {
		for(int num : arr) {
			System.out.println(num + " ");
		}
	}

}
