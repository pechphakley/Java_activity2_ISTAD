package co.istad.exception;


import java.util.*;
import java.util.stream.Collectors;

public class UserApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<User> users = new ArrayList<>();

        do {
            try {
                System.out.println("\n=== Enter User Information ===");

                System.out.print("Enter ID (must start with ISTAD): ");
                String id = scanner.nextLine();

                System.out.print("Enter username (5+ letters/underscores only): ");
                String username = scanner.nextLine();

                System.out.print("Enter email: ");
                String email = scanner.nextLine();

                System.out.print("Enter password (8+ chars, mix of cases, numbers, special chars): ");
                String password = scanner.nextLine();

                System.out.print("Enter role(s) [ADMIN,USER,SUBSCRIBER] (comma-separated): ");
                String role = scanner.nextLine();

                Set<String> roles = Arrays.stream(role.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toSet());

                // Create and validate user (validation happens in constructor)
                User user = new User(id, username, email, password, roles);
                users.add(user);

                System.out.println("\n✓ User added successfully!");
                System.out.println("Total users: " + users.size());

                // Display all users
                System.out.println("\n=== All Users ===");
                users.forEach(u -> System.out.println(u));

                System.out.print("\nAdd another user? (yes/no): ");
                String choice = scanner.nextLine().toLowerCase();
                if (!choice.equals("yes")) {
                    break;
                }

            } catch (UserAppInvalid e) {
                System.out.println("\n✗ Validation Error: " + e.getMessage());
                System.out.println("Please try again.\n");
            } catch (Exception e) {
                System.out.println("\n✗ Unexpected Error: " + e.getMessage());
                e.printStackTrace();
                System.out.println("Please try again.\n");
            }
        } while (true);

        scanner.close();
        System.out.println("\n=== Program Ended ===");
        System.out.println("Total users created: " + users.size());
    }
}