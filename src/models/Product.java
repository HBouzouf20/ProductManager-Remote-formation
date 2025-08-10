package models;

import helpers.AppTools;

public class Product {
    private final int id;
    private String name;
    private double price;
    private int quantity;
    private final String reference;

    private static int PRODUCT_ID_COUNTER = 0;
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.reference = AppTools.generateProductReference();
        this.id = PRODUCT_ID_COUNTER++;
    }


    public Product() {
        this.id = PRODUCT_ID_COUNTER++;
        this.reference = AppTools.generateProductReference();
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReference() {
        return reference;
    }

    @Override
    public String toString() {
        return """
               🛍️  FICHE PRODUIT
               ───────────────────────────────
               🏷️ Name        : %s
               💰 Price       : %.2f MAD
               📦 Quantity    : %d
               📝 Reference   : %s
               """.formatted(name, price, quantity, reference);
    }
}
