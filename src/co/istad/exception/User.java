package co.istad.exception;



import java.util.Set;
import java.util.HashSet;
import java.util.regex.Pattern;

public class User {
    private String id;
    private String username;
    private String email;
    private String password;
    private Set<String> role;

    // Valid roles
    private static final Set<String> VALID_ROLES = Set.of("ADMIN", "USER", "SUBSCRIBER");

    // Email pattern
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    // Password pattern: at least 8 chars, contains lowercase, uppercase, digit, special char
    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    public User(String id, String username, String email, String password, Set<String> role) {
        validateId(id);
        validateUsername(username);
        validateEmail(email);
        validatePassword(password);
        validateRoles(role);

        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = new HashSet<>(role);
    }

    // Validation methods
    private void validateId(String id) {
        if (!id.startsWith("ISTAD")) {
            throw new InvalidIdException("ID must start with 'ISTAD'");
        }
    }

    private void validateUsername(String username) {
        if (username.length() < 5) {
            throw new InvalidUsernameException("Username must be at least 5 characters long");
        }

        if (!username.matches("^[a-zA-Z_]+$")) {
            throw new InvalidUsernameException("Username can only contain letters and underscores");
        }
    }

    private void validateEmail(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidEmailPatternException(
                    "Invalid email format. Example: user@example.com"
            );
        }
    }

    private void validatePassword(String password) {
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new InvalidPasswordException(
                    "Password must be at least 8 characters long and contain:\n" +
                            "- At least one lowercase letter\n" +
                            "- At least one uppercase letter\n" +
                            "- At least one digit\n" +
                            "- At least one special character (@$!%*?&)"
            );
        }
    }

    private void validateRoles(Set<String> roles) {
        for (String role : roles) {
            if (!VALID_ROLES.contains(role.toUpperCase())) {
                throw new InvalidRoleException(
                        "Invalid role: " + role + ". Valid roles are: ADMIN, USER, SUBSCRIBER"
                );
            }
        }
    }

    // Setters with validation
    public void setId(String id) {
        validateId(id);
        this.id = id;
    }

    public void setUsername(String username) {
        validateUsername(username);
        this.username = username;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    public void setPassword(String password) {
        validatePassword(password);
        this.password = password;
    }

    public void setRole(Set<String> role) {
        validateRoles(role);
        this.role = new HashSet<>(role);
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Set<String> getRole() {
        return new HashSet<>(role);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='[PROTECTED]'" +
                ", role=" + role +
                '}';
    }
}