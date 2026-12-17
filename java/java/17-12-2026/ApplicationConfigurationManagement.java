
class ApplicationConfig {

    static final String appName;
    static final String version;
    static final int maxSessions;

    static {
        appName = "Student Management System";
        version = "1.0";
        maxSessions = 500;
    }

    static void displayConfiguration() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxSessions);
    }

    static boolean isVersionSupported(String requestedVersion) {
        return version.equals(requestedVersion);
    }
}

public class ApplicationConfigurationManagement {

    public static void main(String[] args) {

        ApplicationConfig.displayConfiguration();

        String checkVersion = "1.0";

        if (ApplicationConfig.isVersionSupported(checkVersion)) {
            System.out.println("Version " + checkVersion + " is supported");
        } else {
            System.out.println("Version " + checkVersion + " is not supported");
        }
    }
}
