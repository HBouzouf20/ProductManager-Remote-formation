package service;

import models.Client;

import java.util.List;

public interface ClientService {
    void addClient(Client client);
    void updateClient(Client client);
    void deleteClient(String reference);
    Client getClient(String reference);
    List<Client> getAllClients();
}
