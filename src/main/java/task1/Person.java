package task1;

import java.util.Objects;

/**
 * Immutable-класс с изменяемым классом внутри.
 */
public final class Person {

    private final String name;
    private final Address address;

    public Person(String name, Address address) {
        this.name = Objects.requireNonNull(name, "name");
        this.address = new Address(Objects.requireNonNull(address, "address"));
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return new Address(address);
    }

    // "изменяющие" методы → возвращают НОВЫЙ объект
    public Person withName(String newName) {
        return new Person(newName, address);
    }

    public Person withCity(String newCity) {
        Address copy = new Address(address);
        copy.setCity(newCity);
        return new Person(name, copy);
    }

    public Person withStreet(String newStreet) {
        Address copy = new Address(address);
        copy.setStreet(newStreet);
        return new Person(name, copy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;
        return name.equals(p.name) && address.equals(p.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', address=" + address + "}";
    }
}