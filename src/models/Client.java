package models;


import helpers.AppTools;

import java.time.LocalDate;

public class Client extends Person{
    private final String reference;

    public Client(){
        super();
        this.reference = AppTools.generateClientReference();
    }

    public Client(String name, LocalDate birthDay, String phone, String email, String address) {
        super(name, birthDay, phone, email, address);
        this.reference = AppTools.generateClientReference();
    }

    public String getReference() {
        return reference;
    }

}
