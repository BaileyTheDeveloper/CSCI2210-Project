package realestate;

import java.util.ArrayList;
import java.util.List;

public class GUIUserService {
    static final String[] COLUMNS = {"User ID", "Role", "Name", "Email", "Phone", "Active"};
    private final UserManager users;
    private final RegistrationService registration;
    private final String currentUserId;

    GUIUserService(UserManager users, RegistrationService registration, String currentUserId) {
        this.users = users;
        this.registration = registration;
        this.currentUserId = currentUserId;
    }

    String create(String name, String email, String phone, String password, String specialty, boolean maintenance) {
        name = required(name, "Name");
        email = required(email, "Email");
        phone = required(phone, "Phone number");
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required.");
        }
        User user = maintenance
                ? registration.registerMaintenanceStaff(name, email, phone, password, specialty.trim())
                : registration.registerOwner(name, email, phone, password);
        if (user == null) {
            throw new IllegalArgumentException("An account with that email already exists.");
        }
        return "Account created with user ID " + user.getUserId() + ".";
    }

    List<String[]> rows() {
        List<String[]> rows = new ArrayList<>();
        for (User user : users.getUsers()) {
            rows.add(new String[]{user.getUserId(), user.getClass().getSimpleName(), user.getName(),
                user.getEmail(), user.getPhoneNumber(), user.isActive() ? "Yes" : "No"});
        }
        return rows;
    }

    String edit(String id, String name, String email, String phone, String password) {
        User user = users.findUserById(required(id, "User ID"));
        if (user == null) {
            throw new IllegalArgumentException("User not found.");
        }
        name = name.trim().isEmpty() ? user.getName() : name.trim();
        email = email.trim().isEmpty() ? user.getEmail() : email.trim();
        phone = phone.trim().isEmpty() ? user.getPhoneNumber() : phone.trim();
        User match = users.findUserByEmail(email);
        if (match != null && match != user) {
            throw new IllegalArgumentException("Another user already has that email address.");
        }
        user.updateAccount(name, email, phone, password.isEmpty() ? user.getPassword() : password);
        return "User updated successfully.";
    }

    String delete(String id) {
        id = required(id, "User ID");
        if (id.equalsIgnoreCase(currentUserId)) {
            throw new IllegalArgumentException("You cannot delete the currently logged-in account.");
        }
        if (!users.removeUser(id)) {
            throw new IllegalArgumentException("User not found.");
        }
        return "User " + id + " removed successfully.";
    }

    private static String required(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required.");
        }
        return value.trim();
    }
}
