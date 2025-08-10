package models;

import helpers.AppTools;
import net.datafaker.Faker;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private final int id;
    private Client client;
    private List<Product> products;
    private final LocalDateTime orderDate;
    private final String reference;
    private static int ORDER_COUNTER;


    public Order( Client client, List<Product> products, LocalDateTime orderDate) {
        this.id = ORDER_COUNTER++;
        this.reference = AppTools.generateOrderReference();
        this.client = client;
        this.products = products;
        this.orderDate = LocalDateTime.now();
    }
    public Order(){
        this.id = ORDER_COUNTER++;
        this.reference = AppTools.generateOrderReference();
        this.orderDate = LocalDateTime.now();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public String getReference() {
        return reference;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("🧾 FACTURE DE COMMANDE\n");
        sb.append("🆔 Référence : ").append(reference).append("\n");
        sb.append("⏰ Date      : ").append(orderDate).append("\n\n");

        sb.append("👤 CLIENT\n");
        sb.append(client).append("\n\n");

        sb.append("📦 PRODUITS COMMANDÉS\n");

        double total = 0.0;
        for (Product p : products) {
            sb.append(" - ").append(p).append("\n");
            total += p.getPrice(); // suppose que getPrice() existe
        }

        sb.append("\n💰 TOTAL : ").append(String.format("%.2f MAD", total)).append("\n");

        return sb.toString();
    }

}
