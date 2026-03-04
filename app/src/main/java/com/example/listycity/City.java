package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * This is a constructor for City
     * @param city
     * This is the city name
     * @param province
     * This is the province name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the city name
     * @return
     * Return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * This returns the province name
     * @return
     * Return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * This compares two cities based on their name
     * @param city
     * This is the city to compare with
     * @return
     * Return 0 if equal, negative if this city name is lexicographically smaller, positive otherwise
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * This checks if two cities are equal based on name and province
     * @param o
     * This is the object to compare with
     * @return
     * Return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) && Objects.equals(province, city1.province);
    }

    /**
     * This returns the hash code of the city
     * @return
     * Return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
