package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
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
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList list = mockCityList();
        assertTrue(list.hasCity(mockCity())); // should find Edmonton
        assertFalse(list.hasCity(new City("Calgary", "Alberta"))); // shouldn't find Calgary
    }

    @Test
    void testDeleteRemovesCity() {
        CityList list = mockCityList();
        City edmonton = mockCity();
        assertTrue(list.hasCity(edmonton)); // Edmonton should be in list
        list.deleteCity(edmonton);
        assertFalse(list.hasCity(edmonton)); // now it should be gone
        assertEquals(0, list.countCities()); // list should now be empty
    }

    @Test
    void testDeleteThrowsExceptionIfAbsent() {
        CityList list = mockCityList();
        City notPresent = new City("Regina", "Saskatchewan");
        assertThrows(IllegalArgumentException.class, () -> {
            list.deleteCity(notPresent);
        });
    }

    @Test
    void testCountCities() {
        CityList list = mockCityList();
        assertEquals(1, list.countCities());
        list.add(new City("Charlottetown", "Prince Edward Island"));
        assertEquals(2, list.countCities());
    }
}
