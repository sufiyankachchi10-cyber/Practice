package polymorphism;

public class Multiply {
	void multiply(int a, int b) {
        System.out.println("Multiplication of integers: " + (a * b));
    }
}

class MultiplyDouble extends Multiply {
    @Override
    void multiply(int a, int b) {
        double x = 2.5, y = 3.2;
        System.out.println("Multiplication of doubles: " + (x * y));
    }
}