package Practice1;

public class Employee {
		    String name;
	    double salary;


	    Employee(String name, double salary) {
	        this.name = name;
	        this.salary = salary;
	    }
	}

	class Manager extends Employee {

	    double bonus;

	
	    Manager(String name, double salary, double bonus) {
	        super(name, salary);
	        this.bonus = bonus;
	    }

	 
	    void calculateTotalSalary() {
	        double totalSalary = salary + bonus;
	        System.out.println("Name: " + name);
	        System.out.println("Basic Salary: " + salary);
	        System.out.println("Bonus: " + bonus);
	        System.out.println("Total Salary: " + totalSalary);
	    }
	}