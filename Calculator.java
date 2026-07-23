package polymorphism;

public class Calculator {
	    int add(int a, int b) {
	        return a + b;
	    }
	}

	class AdvancedCalculator extends Calculator {
	    @Override
	    int add(int a, int b) {
	        return a + b + 10;
	    }
	}