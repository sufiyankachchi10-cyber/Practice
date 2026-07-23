package polymorphism;

public class Sum {
	void sum() {
        int a = 10, b = 20;
        System.out.println("Sum of integers = " + (a + b));
    }
}

class FloatSum extends Sum {
    @Override
    void sum() {
        float a = 10.5f, b = 20.5f;
        System.out.println("Sum of floats = " + (a + b));
    }
}