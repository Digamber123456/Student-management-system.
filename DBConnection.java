import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class DBConnection {
    private static String url = "jdbc:mysql://localhost:3306/studentdb";
    private static String user;
    private static String password;

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        if (user == null) {
            // ask for credentials once
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter MySQL username: ");
            user = sc.nextLine();
            System.out.print("Enter MySQL password: ");
            password = sc.nextLine();
        }
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }
}
