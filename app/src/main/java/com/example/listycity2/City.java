package com.example.listycity2;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Represents a City defined by its city name and province/territory name.
 * <p>
 * City objects are considered equal if they have the same city name and province name.
 */
public class City implements Comparable<City> {

    /** The city name (e.g., "Edmonton"). */
    private final String city;

    /** The province/territory name (e.g., "Alberta"). */
    private final String province;

    /**
     * Creates a new City.
     *
     * @param city     the city name
     * @param province the province/territory name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * Returns the province/territory name.
     *
     * @return the province/territory name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares this City to another City by city name (lexicographic order).
     *
     * @param other the other City
     * @return negative if this comes before other, 0 if equal by name, positive otherwise
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks if this City is equal to another object.
     * Two cities are equal if both city name and province name match.
     *
     * @param o the other object
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code for this City
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

    /**
     * Returns a readable representation of the city.
     *
     * @return a string representation
     */
    @NonNull
    @Override
    public String toString() {
        return city + ", " + province;
    }
}