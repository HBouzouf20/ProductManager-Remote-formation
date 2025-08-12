package models;

import java.time.LocalDate;

public class Provider extends Person{
    public Provider() {
        super();
    }

    public Provider(String name, LocalDate birthDay, String phone, String email, String address) {
        super(name, birthDay, phone, email, address);
    }
}
