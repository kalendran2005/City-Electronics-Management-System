import java.util.Scanner;

public class AdminLogin {
    public static void main(String[] args) {
        Scanner obj1 = new Scanner(System.in);
        String Username = "Code First Solution";
        String Password = "27062005";
        boolean access_Granted = false;

        while (!access_Granted) {
            System.out.print("Enter username: ");
            String username = obj1.nextLine();
            System.out.print("Enter password: ");
            String password = obj1.nextLine();

            if (username.equals(Username) && password.equals(Password)) {
                System.out.println("Successfully Accessed. Welcome!");
                access_Granted = true;
            } else {
                System.out.println("Incorrect username or password. Please try again.");
            }
        }
    }
}
