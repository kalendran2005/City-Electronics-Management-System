import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Customer_Login {
    static class User {
        String email;
        String password;

        User(String email, String password) {
            this.email = email;
            this.password = password;
        }
    }
    public static void main(String[] args) {
        Scanner obj5 = new Scanner(System.in);
        Map<String, String> userID = new HashMap<>();

        // Sample users for testing
        userID.put("kalai@gmail.com", "60005000");
        userID.put("dinesh@gmail.com", "500300");

        boolean loggedIn = false;

        while (!loggedIn) {
            System.out.print("Enter Email ID: ");
            String email = obj5.nextLine();
            System.out.print("Enter Password: ");
            String password = obj5.nextLine();

            if (userID.containsKey(email) && userID.get(email).equals(password)) {
                loggedIn = true;
                System.out.println("Login successful. Welcome to the system!");
            } else {
                System.out.println("Email ID or password is incorrect. Please try again.");
            }
        }

        System.out.println("You have entered the system.");

        obj5.close();
    }
}
