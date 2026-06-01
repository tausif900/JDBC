package studentManagement;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

//		so that we can call add student method.
		StudentDao studentDao = new StudentDao();

		while (true) {
			System.out.println("=====Welcone=====");
			System.out.println("1.Add Student");
			System.out.println("2.View Student");
			System.out.println("3.Update Student");
			System.out.println("4.Delete Student");
			System.out.println("5.Search Student");
			System.out.println("6.Exit");
			int choice = input.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter Student details");
				System.out.println("Id:");
				int id = input.nextInt();

				System.out.println("Name:");
				String name = input.next();

				System.out.println("City:");
				String city = input.next();

				Student student = new Student(id, name, city);

				studentDao.addStudent(student);
				System.out.println("Student Added");

				break;
			case 2:

				studentDao.viewStudents();

				break;
			case 3:

				System.out.println("Enter id to update");
				int sID = input.nextInt();

				System.out.println("Enter new city:");
				String nextCity = input.next();

				studentDao.updateStudent(sID, nextCity);

				break;
			case 4:
				System.out.println("Enter Id to delete");
				int idToDelete = input.nextInt();

				studentDao.deleteStudent(idToDelete);

				break;
			case 5:
				System.out.println("Enter ID to search:");
				int searchID = input.nextInt();

				studentDao.searchStudent(searchID);

				break;
			case 6:
				System.out.println("Thankyou ! ! !..........");
//	successfull termination of the programme . terminates the JVM
				System.exit(0);
			default:
				System.out.println("Invalid input");
			}
		}
	}
}

//	1-6-20206.
//	Java project either Multithreading or JDBC CRUD operation for Doctor Appointment System.