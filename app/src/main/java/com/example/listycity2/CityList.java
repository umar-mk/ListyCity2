package com.example.listycity2;

import com.example.listycity2.City;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores and manages a list of {@link City} objects.
 */
public class CityList {

    /** Internal storage for cities. */
    private final List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * @param city candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists in the list.");
        }
        cities.add(city);
    }

    /**
     * Returns a sorted copy of the city list (sorted by city name).
     *
     * @return sorted list of cities
     */
    public List<City> getCities() {
        List<City> copy = new ArrayList<>(cities);
        Collections.sort(copy);
        return copy;
    }

    /**
     * Checks whether a given city exists in the list.
     *
     * @param city the city to check
     * @return true if the city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list if present.
     *
     * @param city the city to remove
     * @throws IllegalArgumentException if the city is not in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("Cannot delete: city not found.");
        }
        cities.remove(city);
    }

    /**
     * Counts how many cities are currently in the list.
     *
     * @return number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}