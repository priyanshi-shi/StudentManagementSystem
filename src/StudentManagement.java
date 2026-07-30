//
import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASSWORD = "0712";
    static Connection connection;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to database successfully");

            int choice;
            do {
                System.out.println("\n---------- STUDENT MANAGEMENT SYSTEM-------");
                System.out.println("1. Add Student");
                System.out.println("2. View All Student");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent(sc);
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent(sc);
                        break;
                    case 4:
                        deleteStudent(sc);
                        break;
                    case 5:
                        System.out.println("Exiting......goodbye!!");
                        break;
                    default:
                        System.out.println("Invalid Choice, Try again.");
                }
            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("database connection failed");
            e.printStackTrace();
        } finally {
            try {
                if (connection != null)
                    connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    static void addStudent(Scanner sc) {
        try {
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            String query = "INSERT INTO students (name, course, age) VALUES (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setInt(3, age);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("student added successfully");
            }
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    static void viewStudents() {
        try {
            String query = "SELECT * FROM students";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t"
                        + rs.getString("name") + "\t" + rs.getString("course") +
                        "\t" + rs.getInt("age"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching students: " + e.getMessage());
        }
    }

    static void updateStudent(Scanner sc) {
        try {
            System.out.print("Enter Student Id to Update: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter new Name: ");
            String name = sc.nextLine();
            System.out.print("Enter new Course: ");
            String course = sc.nextLine();
            System.out.print("Enter new Age: ");
            int age = sc.nextInt();

            String query = "UPDATE students SET name=?, course=?, age=? where id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setInt(3, age);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated Successfully");
            } else {
                System.out.println("No student found with ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    static void deleteStudent(Scanner sc) {
        try {
            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();
            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("No student found with ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}
