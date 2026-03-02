package creationalpatterns.singleton;

public class OrderService {

    public void processOrder() {

        AppConfigManager config1 = AppConfigManager.getInstance();
        AppConfigManager config2 = AppConfigManager.getInstance();

        System.out.println(config1.getAppName());

        // Checking if both references point to same object
        System.out.println("Same instance? " + (config1 == config2));
    }
}
