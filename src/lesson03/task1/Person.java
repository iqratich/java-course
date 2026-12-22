package lesson03.task1;

import java.time.LocalDate;
import java.util.Scanner;

public class Person {
    private String fullName;
    private LocalDate birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;

    public void input(Scanner in) {
        setFullName(Input.read(in, "ФИО"));
        setBirthDate(LocalDate.parse(Input.read(in, "Дата рождения (ГГГГ-ММ-ДД)")));
        setPhone(Input.read(in, "Телефон"));
        setCity(Input.read(in, "Город"));
        setCountry(Input.read(in, "Страна"));
        setAddress(Input.read(in, "Домашний адрес"));
    }

    public void print() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Дата рождения: " + birthDate);
        System.out.println("Телефон: " + phone);
        System.out.println("Город: " + city);
        System.out.println("Страна: " + country);
        System.out.println("Домашний адрес: " + address);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCity() { return city; }
    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() { return country; }
    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) {
        this.address = address;
    }
}
