package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Person {
    private final int id;
    private String name;
    private LocalDate birthDay;
    private String phone;
    private String email;
    private String address;
    private static int CLIENT_COUNTER;


    public Person() {
        this.id = ++CLIENT_COUNTER;
        System.out.println(this.id);
    }

    public Person(String name, LocalDate birthDay, String phone, String email, String address) {
        this.id = ++CLIENT_COUNTER;
        this.name = name;
        this.birthDay = birthDay;
        this.phone = phone;
        this.email = email;
        this.address = address;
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

    public LocalDate getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(LocalDate birthDay) {
        this.birthDay = birthDay;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        return """
                👤 FICHE %s
                ──────────────────────────────
                    ID         : %s
                👥 Name        : %s
                🎂 Birthday    : %s
                🏠 Address     : %s
                📞 Phone       : %s
                """.formatted(this.getClass().getSimpleName(),this.id, name, birthDay.format(formatter), address, phone);
    }
}
