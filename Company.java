package Static;

public class Company {
	static String companyName;
	
	static {
		companyName = "OpenAI";
	}
	public static void main(String[] args) {
		System.out.println(companyName);
		
	}

}
