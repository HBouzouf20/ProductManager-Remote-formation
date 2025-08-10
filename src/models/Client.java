package models;

import helpers.AppTools;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Client {
    private final int id; //PK
    private String name;
    private LocalDate birthday;
    private String address;
    private String phone; //UNIQUE
    private final String clientReference;

    private static int CLIENT_COUNTER;
    public Client(String name, LocalDate birthday, String address, String phone) {
        this.id = CLIENT_COUNTER++;
        this.name = name;
        this.birthday = birthday;
        this.address = address;
        this.phone = phone;
        this.clientReference = AppTools.generateReference();
    }
    public Client(){
        this.id = CLIENT_COUNTER++;
        this.clientReference = AppTools.generateReference();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public static int getClientCounter() {
        return CLIENT_COUNTER;
    }

    public static void setClientCounter(int clientCounter) {
        CLIENT_COUNTER = clientCounter;
    }

    public int getId() {
        return id;
    }

    public String getClientReference() {
        return clientReference;
    }


    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        return """
               👤 FICHE CLIENT
               ──────────────────────────────
               🆔 Reference   : %s
               👥 Name        : %s
               🎂 Birthday    : %s
               🏠 Address     : %s
               📞 Phone       : %s
               """.formatted(
                clientReference,
                name,
                birthday.format(formatter),
                address,
                phone
        );
    }

}
