package polymorphism;

public class Login {
	    void login(String username) {
	        System.out.println("Login with username: " + username);
	    }
	    void login(String username, String password) {
	        System.out.println("Login with username: " + username);
	        System.out.println("Password entered: " + password);
	    }
}
