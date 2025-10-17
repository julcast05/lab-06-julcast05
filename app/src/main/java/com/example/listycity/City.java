package com.example.listycity;

/**
 * This class represents a City with a name and province
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Construct a City
     * @param city
     * @param province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Get the city name
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Get the province name
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compare cities by their name
     * @param o the object to be compared.
     * @return 0 if two values are equal
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Two cities are equal if both name and province match.
     * Required so that .contains() and removal work properly.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Hash code consistent with equals.
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return city + ", " + province;
    }
}
