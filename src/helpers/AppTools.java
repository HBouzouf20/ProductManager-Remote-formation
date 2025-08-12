package helpers;

import net.datafaker.Faker;

public class AppTools {
    private static final Faker faker = new Faker();

    /**
     * Reference generator method , for Client object
     * @return String
     */
    public static String generateClientReference(){
        return "CLT-" + faker.number().digits(6);
    }
    /**
     * Reference generator method , for Product object
     * @return String
     */
    public static String generateProductReference(){
        return "PRD-" + faker.bothify("??##-###");
    }
    /**
     * Reference generator method , for Order object
     * @return String
     */
    public static String generateOrderReference(){
        return "ORD-" + faker.bothify("??##-###");
    }
}
