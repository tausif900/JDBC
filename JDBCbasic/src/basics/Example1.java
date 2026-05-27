package basics;

public class Example1 {
	public static void main(String[] args) {
//		Step1: Register the Driver Class.
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
