package task1;

import java.util.Objects;

/**
 * Изменяемый (mutable) класс — простая модель адреса.
 */
public class Address {
    private String city;
    private String street;

    public Address(String city, String street) {
        this.city = city;
        this.street = street;
    }

    public Address(Address other) {
        this(other.city, other.street);
    }

    public String getCity()   { return city; }
    public String getStreet() { return street; }

    public void setCity(String city)     { this.city = city; }
    public void setStreet(String street) { this.street = street; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Address a)) return false;
        return Objects.equals(city, a.city) && Objects.equals(street, a.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street);
    }

    @Override
    public String toString() {
        return "Address{city='" + city + "', street='" + street + "'}";
    }
}