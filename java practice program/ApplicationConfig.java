
class ApplicationConfig {

    static String appName;
    static String version;
    static int maxUsers;

    // Static block
    static {
        appName = "MyApplication";
        version = "1.0";
        maxUsers = 100;
    }

    // Display configuration
    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    // Check version
    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version is supported");
        } else {
            System.out.println("Version is not supported");
        }
    }

    public static void main(String[] args) {

        ApplicationConfig.display();

        ApplicationConfig.checkVersion("1.0");
    }
}
