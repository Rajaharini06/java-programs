
class LoginSecurity {

    String username;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    LoginSecurity(String name) {
        username = name;
    }

    void login(boolean correctPassword) {

        if (!checkLogin(this)) {
            System.out.println(username + " Account is Locked");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + attempts);

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }

        System.out.println();
    }

    static boolean checkLogin(LoginSecurity user) {
        return !user.locked && user.attempts < maxAttempts;
    }

    public static void main(String[] args) {

        LoginSecurity u1 = new LoginSecurity("Arun");
        LoginSecurity u2 = new LoginSecurity("Bala");
        LoginSecurity u3 = new LoginSecurity("Charan");

        // Successful login
        u1.login(true);

        // Incorrect passwords
        u2.login(false);
        u2.login(false);
        u2.login(false);

        // Account locked
        u2.login(true);

        // Another user login
        u3.login(false);
        u3.login(true);
    }
}
