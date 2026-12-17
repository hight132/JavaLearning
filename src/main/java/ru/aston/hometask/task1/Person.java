package ru.aston.hometask.task1;

import java.util.Objects;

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

    public Person withName(String newName) {
        return new Person(newName, address);
    }

    public Person withCity(String newCity) {
        return new Person(name, new Address(newCity, address.getStreet()));
    }

    public Person withStreet(String newStreet) {
        return new Person(name, new Address(address.getCity(), newStreet));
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