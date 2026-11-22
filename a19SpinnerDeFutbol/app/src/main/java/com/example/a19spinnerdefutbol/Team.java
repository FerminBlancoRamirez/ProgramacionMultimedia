package com.example.a19spinnerdefutbol;

public class Team {

    private String name;
    private String city;
    private String country;
    private int year;
    private int crest;

    //constructor
    public Team(String name, String city, String country, int year, int crest) {
        this.name = name;
        this.city = city;
        this.country = country;
        this.year = year;
        this.crest = crest;
    }

    //getters y setters
    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public int getYear() {
        return year;
    }

    public int getCrest() {
        return crest;
    }

    @Override
    public String toString() {
        return "Team{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", year=" + year +
                ", crest=" + crest +
                '}';
    }
}
