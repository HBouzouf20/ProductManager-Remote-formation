import models.Client;
import models.Product;
import models.Provider;
import net.datafaker.Faker;
import service.ClientService;
import service.ClientServiceImp;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();
        Provider provider = new Provider();
        provider.setBirthDay(faker.timeAndDate().birthday());
        Client client1 = new Client();
        client1.setBirthDay(faker.timeAndDate().birthday());
        System.out.println(provider);

        System.out.println(client1);

    }
}