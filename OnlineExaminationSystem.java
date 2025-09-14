// File: OnlineExaminationSystem.java
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OnlineExaminationSystem {

    private static Map<String, User> users = new HashMap<>();
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Add a sample user for testing
        users.put("aditya", new User("aditya", "pass123", "Aditya Pande"));

        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n===== Welcome to the Online Examination System =====");
        System.out.println("1. Login");
        System.out.println("2. Exit");
        System.out.print("Please select an option: ");
        int choice = getIntInput();

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                System.out.println("Thank you for using the system. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void showUserMenu() {
        System.out.println("\n===== Dashboard =====");
        System.out.println("Welcome, " + currentUser.getName() + "!");
        System.out.println("1. Start Exam");
        System.out.println("2. Update Profile & Password");
        System.out.println("3. Logout");
        System.out.print("Please select an option: ");
        int choice = getIntInput();

        switch (choice) {
            case 1:
                startExam();
                break;
            case 2:
                updateProfile();
                break;
            case 3:
                logout();
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void login() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User user = users.get(userId);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid User ID or Password.");
        }
    }

    private static void updateProfile() {
        System.out.println("\n--- Update Profile ---");
        System.out.print("Enter new name (or press Enter to keep current): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            currentUser.setName(newName);
            System.out.println("Name updated successfully.");
        }

        System.out.print("Enter new password (or press Enter to keep current): ");
        String newPassword = scanner.nextLine();
        if (!newPassword.isEmpty()) {
            currentUser.setPassword(newPassword);
            System.out.println("Password updated successfully.");
        }
    }
    
    private static void startExam() {
        // Exam duration set to 1 minute for quick testing
        System.out.println("\nStarting exam... You have 1 minute.");
        Exam exam = new Exam(1); 
        exam.start();
    }


    private static void logout() {
        currentUser = null;
        System.out.println("You have been logged out.");
    }

    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Return an invalid choice
        }
    }
}


