package basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Example1 {
	public static void main(String[] args) {
//		Step1: Register the Driver Class.
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
//			Step2: Create a connection between java program and MYSQL.
			String url = "jdbc:mysql://localhost:3306/student_management";
			String username = "root";
			String password = "root";

//			Driver Manager Class has one static method called getConnection() method.
//			getConnection() will give us connection ka object. and that obj represents connection between MYSQL and the java programme.

			Connection connection = DriverManager.getConnection(url,username,password); // here we get the obj of
																							// connection and we stored
																							// in a variable.

			if (!connection.isClosed()) {
				System.out.println("Connection is established");
			}

//			Step:3  Now we create a Statement ka obj that helps us to run the queries. statement obj hume query execute krne ke lie help krta hai.
//			connection has a method called createStatement(). and it gives statement ka obj.
			Statement statement = connection.createStatement();

//			Step4: Write a Query.
			String query = "INSERT INTO student VALUES (103,'Saif','Mumbai')";

//			Now statement has executeUpdate method that ask a sql query parameter to execute and then it return int. and is only used for INSERT,UPDATE,DELETE.
//	This int tells us how may rows has effected.
			int rows = statement.executeUpdate(query);
			System.out.println(rows + " affected");

//			Now close the connection as the work fininsh.
			connection.close();

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
