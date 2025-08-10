package service;

import database.MemoryDatabase;
import models.Client;

import java.util.List;

public class ClientServiceImp implements ClientService {
    private final List<Client> clients = MemoryDatabase.CLIENT_DB;
    @Override
    public void addClient(Client client) {
        clients.add(client); // last index will be reserved to the new client
    }

    @Override
    public void updateClient(Client client) {
        Client c = getClient(client.getClientReference()); // retrieve from database
        if (c != null) {
            c.setName(client.getName());
            c.setAddress(client.getAddress());
            c.setPhone(client.getPhone());
        }
        /**
         * TODO Retrieve index of client and update client data
         */
        clients.remove(client);
        clients.add(client);
    }

    @Override
    public void deleteClient(String reference) {
        clients.remove(getClient(reference));
    }

    @Override
    public Client getClient(String reference) {
        for (Client client : clients) {
            if (client.getClientReference().equals(reference)) {
                return client;
            }
        }
        /**
         * TODO add exception (NotFoundException)
         */
        return null;
    }

    @Override
    public List<Client> getAllClients() {
        return clients;
    }
}
