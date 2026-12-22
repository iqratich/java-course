package lesson03.task2;

import lesson03.task1.Input;
import java.util.Scanner;

public class City {
    private String name;
    private String region;
    private String country;
    private long population;
    private String postalCode;
    private String phoneCode;

    public void input(Scanner in) {
        setName(Input.read(in, "Город"));
        setRegion(Input.read(in, "Регион"));
        setCountry(Input.read(in, "Страна"));
        setPopulation(Long.parseLong(Input.read(in, "Количество жителей")));
        setPostalCode(Input.read(in, "Почтовый индекс"));
        setPhoneCode(Input.read(in, "Телефонный код"));
    }

    public void print() {
        System.out.println("Город: " + name);
        System.out.println("Регион: " + region);
        System.out.println("Страна: " + country);
        System.out.println("Количество жителей: " + population);
        System.out.println("Почтовый индекс: " + postalCode);
        System.out.println("Телефонный код: " + phoneCode);
    }

    public String getName() { return name; }
    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() { return region; }
    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() { return country; }
    public void setCountry(String country) {
        this.country = country;
    }

    public long getPopulation() { return population; }
    public void setPopulation(long population) {
        if (population < 0) throw new IllegalArgumentException("Число жителей не может быть отрицательным");
        this.population = population;
    }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }
}
