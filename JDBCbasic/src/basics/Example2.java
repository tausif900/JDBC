package basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class Example2 {
	public static void main(String[] args) {
		try {
//			Register the Driver Class
			Class.forName("com.mysql.cj.jdbc.Driver");
//			Create Conncetion using Driver Class
			String url = "jdbc:mysql://localhost:3306/student_management";
			String username = "root";
			String password = "root";

			Connection connection = DriverManager.getConnection(url, username, password);

//			Create Statement class ka object.
//			It helps to execute the queries.
			Statement statement = connection.createStatement();

//			Write query.
			String query = "SELECT * FROM student";

//			For SELECT query we have to use executeQuery()method and it return ResultSet ka object,

			ResultSet resultSet = statement.executeQuery(query);

//			Here next() is a pointer that point towards the rows and everytime if we write next, it moves towards the next row and it return true if data present and false if data is not present.

			while (resultSet.next()) {
				System.out.println(resultSet.getInt(1)); 	// here as the first column of table is of integer type we wrote getInt.
				System.out.println(resultSet.getString(2)); // here as the second column of table is of String type we wrote getString.
				System.out.println(resultSet.getString(3)); // here as the third column of table is of String type we wrote getString.
				System.out.println("----------------------");
			}
//			Last Step
			connection.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
