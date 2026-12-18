public class org.example {

    public static void main(String[] args) {

        String environment =
                System.getProperty("environment", "not-set");

        String url =
                System.getProperty("base.url", "not-set");

        System.out.println("Environment: " + environment);
        System.out.println("URL: " + url);
    }
}