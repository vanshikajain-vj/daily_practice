package creationalpatterns.singleton;

public class AppConfigManager {

    // Private static instance
    private static AppConfigManager instance;

    // Private constructor
    private AppConfigManager() {
        System.out.println("Configuration Loaded...");
    }

    // Public method to return single instance
    public static synchronized AppConfigManager getInstance() {
        if (instance == null) {
            instance = new AppConfigManager();
        }
        return instance;
    }

    public String getAppName() {
        return "Inventory Management System";
    }
}
