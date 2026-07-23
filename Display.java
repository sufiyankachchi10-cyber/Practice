package polymorphism;

public class Display {
	void display() {
        System.out.println("Integer Value: 100");
    }
}

class DisplayString extends Display {
    @Override
    void display() {
        System.out.println("String Value: Hello Java");
    }
}
	