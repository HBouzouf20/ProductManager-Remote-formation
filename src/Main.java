import models.Client;
import models.Product;
import net.datafaker.Faker;
import service.ClientService;
import service.ClientServiceImp;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();

        ClientService service = new ClientServiceImp();
        for (int i = 0; i < 5; i++) {
            service.addClient(new Client(faker.name().fullName(), faker.timeAndDate().birthday(), faker.address().fullAddress(), faker.phoneNumber().cellPhone()));
        }

        for(Client client : service.getAllClients()) {
            System.out.println(client);
        }
    }
}