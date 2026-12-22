package lesson03.task3;

import lesson03.task1.Input;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Country {
    private String name;
    private String continent;
    private long population;
    private String phoneCode;
    private String capital;
    private List<String> cities = List.of();

    public void input(Scanner in) {
        setName(Input.read(in, "Страна"));
        setContinent(Input.read(in, "Континент"));
        setPopulation(Long.parseLong(Input.read(in, "Количество жителей")));
        setPhoneCode(Input.read(in, "Телефонный код"));
        setCapital(Input.read(in, "Столица"));
        setCities(Arrays.asList(Input.read(in, "Города через запятую").split("\\s*,\\s*")));
    }

    public void print() {
        System.out.println("Страна: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Количество жителей: " + population);
        System.out.println("Телефонный код: " + phoneCode);
        System.out.println("Столица: " + capital);
        System.out.println("Города: " + String.join(", ", cities));
    }

    public String getName() { return name; }
    public void setName(String name) {
        this.name = name;
    }

    public String getContinent() { return continent; }
    public void setContinent(String continent) {
        this.continent = continent;
    }

    public long getPopulation() { return population; }
    public void setPopulation(long population) {
        if (population < 0) throw new IllegalArgumentException("Число жителей не может быть отрицательным");
        this.population = population;
    }

    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public String getCapital() { return capital; }
    public void setCapital(String capital) {
        this.capital = capital;
    }

    public List<String> getCities() { return cities; }
    public void setCities(List<String> cities) {
        this.cities = List.copyOf(cities);
    }
}
