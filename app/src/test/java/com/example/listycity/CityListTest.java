package com.example.listycity;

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
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        // Edmonton, Alberta is already in the list from mockCityList()
        // We create a NEW instance with the same name and province to test if hasCity uses equals() correctly
        City city = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(city));
        
        City notInList = new City("Toronto", "Ontario");
        assertFalse(cityList.hasCity(notInList));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");
        
        // Ensure it exists before deletion
        assertTrue(cityList.hasCity(city));
        
        cityList.delete(city);
        
        // Ensure it no longer exists after deletion
        assertFalse(cityList.hasCity(city));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City notInList = new City("Toronto", "Ontario");
        
        // Attempting to delete a city that is not in the list should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(notInList);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        // Initial mock list has 1 city
        assertEquals(1, cityList.countCities());
        
        cityList.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, cityList.countCities());
        
        cityList.delete(new City("Edmonton", "Alberta"));
        assertEquals(1, cityList.countCities());
    }
}
