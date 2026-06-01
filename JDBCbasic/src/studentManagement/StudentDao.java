package studentManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDao {
//	Dao means Data Access Object here we basically add,update,delete methods....

//	It will add student in the Database
	public void addStudent(Student student) {
		Connection connection = DBconnection.getConnection();

//		values will give later.
		String query = "INSERT INTO student VALUES(?,?,?)";

		try {
			PreparedStatement ps = connection.prepareStatement(query);

			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setString(3, student.getCity());

			int rows = ps.executeUpdate();

//			close the connection or else data leakage could happen
			connection.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

//	view  Student table data
	public void viewStudents() {
		Connection connection = DBconnection.getConnection();
		try {
			Statement statement = connection.createStatement();
			String sql = "SELECT * FROM student";
			ResultSet resultSet = statement.executeQuery(sql);

			while (resultSet.next()) {
				System.out.println("----------------------------");
				System.out.println("id: " + resultSet.getInt("id"));
				System.out.println("name: " + resultSet.getString("name"));
				System.out.println("city: " + resultSet.getString("city"));
				System.out.println("----------------------------");
			}

			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

//	it will update the student table with id and city.
	public void updateStudent(int id, String city) {
		Connection connection = DBconnection.getConnection();

		String query = "UPDATE student SET city=? WHERE id=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, city);
			ps.setInt(2, id);

			int rows = ps.executeUpdate();

			System.out.println(rows + " updated");

			connection.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

//	It will delete feom the database 
	public void deleteStudent(int id) {
		Connection connection = DBconnection.getConnection();

		String query = "DELETE FROM student WHERE id=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			System.out.println(rows + " deleted");
			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void searchStudent(int id) {
		Connection connection = DBconnection.getConnection();

		String query = "SELECT * FROM student WHERE id=?";

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			rs.next();
			System.out.println("Student Detail:");
			System.out.println("Name: " + rs.getString("name"));
			System.out.println("City: " + rs.getString("city"));

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

//	normal Statement - (?,?,?)give values later.