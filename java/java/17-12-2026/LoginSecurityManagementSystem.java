
class User {

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded");
        System.out.println("Maximum Attempts: " + maxAttempts);
        System.out.println("-------------------------");
    }

    String username;
    String password;
    int attempts = 0;
    boolean locked = false;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    void login(String enteredPassword) {

        if (!isEligibleForAnotherAttempt(this)) {
            System.out.println(username + " account is locked");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + " Login Successful");
        } else {
            attempts++;

            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + attempts);

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }

        System.out.println("-------------------------");
    }

    static boolean isEligibleForAnotherAttempt(User user) {
        return !user.locked && user.attempts < maxAttempts;
    }

    void displayDetails() {
        System.out.println("Username: " + username);
        System.out.println("Incorrect Attempts: " + attempts);
        System.out.println("Account Locked: " + locked);
        System.out.println("-------------------------");
    }
}

public class LoginSecurityManagementSystem {

    public static void main(String[] args) {

        User u1 = new User("Arun", "arun123");
        User u2 = new User("Priya", "priya123");
        User u3 = new User("Kumar", "kumar123");

        System.out.println("User 1 Login");

        u1.login("arun123");

        System.out.println("User 2 Login");

        u2.login("wrong123");
        u2.login("priya123");

        System.out.println("User 3 Login");

        u3.login("wrong1");
        u3.login("wrong2");
        u3.login("wrong3");
        u3.login("kumar123");

        System.out.println("Final User Details");

        u1.displayDetails();
        u2.displayDetails();
        u3.displayDetails();

        System.out.println("Can Kumar try again? "
                + User.isEligibleForAnotherAttempt(u3));
    }
}
