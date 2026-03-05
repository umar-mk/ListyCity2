package com.example.listycity2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testHasCityTrueForEqualObject() {
        CityList cityList = mockCityList();

        // Different object instance, same values
        City sameCityDifferentObject = new City("Edmonton", "Alberta");

        assertTrue(cityList.hasCity(sameCityDifferentObject));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        City notThere = new City("Calgary", "Alberta");

        assertFalse(cityList.hasCity(notThere));
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = new CityList();
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(1, cityList.countCities());
        assertTrue(cityList.hasCity(new City("Regina", "Saskatchewan"))); // equality test

        cityList.delete(new City("Regina", "Saskatchewan"));

        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(city));
    }

    @Test
    void testDeleteThrowsWhenMissing() {
        CityList cityList = mockCityList();
        City notThere = new City("Toronto", "Ontario");

        assertThrows(IllegalArgumentException.class, () -> cityList.delete(notThere));
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        cityList.add(new City("Edmonton", "Alberta"));
        cityList.add(new City("Regina", "Saskatchewan"));

        assertEquals(2, cityList.countCities());
    }
}