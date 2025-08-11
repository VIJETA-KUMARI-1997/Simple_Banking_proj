package SimpleBankingApplication;
import javax.xml.transform.Result;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.io.Console;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
public class User {

    private Connection connection;
    private Scanner scanner;

    public User(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;

    }

    public void register() {
        scanner.nextLine();
        System.out.println("Full Name: ");
        String full_name = scanner.nextLine();
        System.out.println("Email: ");
        String email = scanner.nextLine();
        System.out.println("Password: ");
        String password = scanner.nextLine();
        String hashedPassword = scanner.nextLine();

//        String hashedPassword = hashpassword(password);

        if (user_exist(email)) {
            System.out.println("User Already Exists for this email address!!");
            return;
        }
        String register_query = " INSERT INTO User(full_name, email, password_hash) VALUES(?,?,?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(register_query);
            preparedStatement.setString(1, full_name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, hashedPassword);

            int affectedRows = preparedStatement.executeUpdate(); //data insert
            if (affectedRows > 0) {
                System.out.println("Registration Successfull !");
            } else {
                System.out.println("Registration Failed ");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String Login() {
        scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        //System.out.print("Password: ");

        //String password = scanner.nextLine();
        // String hashedPassword = hashpassword(password);
        //password =  hashpassword(password);

//         Hash the password.
        System.out.print("Password: ");
        char[] passwordChars = console.readPassword(); // Hides the password input

        String password = new String(passwordChars);
        String hashedPassword = hashpassword(password);

        // It is crucial to clear the character array after use for security
        Arrays.fill(passwordChars, ' ');

        String login_query = "SELECT * FROM user WHERE email = ? AND password = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(login_query);

            preparedStatement.setString(1, email);
            //preparedStatement.setString(2, password); // data retreive
            preparedStatement.setString(2, hashedPassword);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return email;        //user login

            } else {
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;

    }
    // Placeholder for your hashpassword method
    private String hashpassword(String password) {
        // Implement your hashing logic here, e.g., using a library like BCrypt
        return password;
    }
}


    public boolean user_exist(String email)
    {
        String query = "SELECT * FROM user WHERE email = ?";
        try
        {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
//            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                return true;
            }
            else {
                return false;
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return false;
    }

}
