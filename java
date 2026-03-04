import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Login {
    private static Map<String, String> users = new HashMap<>();
    
    static {
        // Sample users
        users.put("user1", "pass123");
        users.put("user2", "pass456");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        if (authenticate(id, password)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid ID or password!");
        }
        
        scanner.close();
    }
    
    private static boolean authenticate(String id, String password) {
        return users.containsKey(id) && users.get(id).equals(password);
    }
}