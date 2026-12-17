package ru.aston.hometask.task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Person (immutable)")
class PersonTest {

    private Address sourceAddress;
    private Person person;

    @BeforeEach
    void setUp() {
        sourceAddress = new Address("Москва", "Тверская");
        person = new Person("Алиса", sourceAddress);
    }

    @Nested
    @DisplayName("Defensive copy")
    class DefensiveCopy {

        @Test
        void when_sourceAddressChanged_then_personKeepsOldCity() {
            sourceAddress.setCity("Питер");
            sourceAddress.setStreet("Невский");

            assertEquals("Москва", person.getAddress().getCity());
            assertEquals("Тверская", person.getAddress().getStreet());
        }

        @Test
        void when_addressFromGetterChanged_then_personKeepsOldCity() {
            Address returned = person.getAddress();
            returned.setCity("Сочи");

            assertEquals("Москва", person.getAddress().getCity());
        }

        @Test
        void when_getAddressCalledTwice_then_returnsDifferentInstances() {
            Address a1 = person.getAddress();
            Address a2 = person.getAddress();

            assertNotSame(a1, a2);
            assertEquals(a1, a2);
        }

        @Test
        void when_personCreated_then_addressIsNotSameReferenceAsSource() {
            assertNotSame(sourceAddress, person.getAddress());
            assertEquals(sourceAddress, person.getAddress());
        }
    }

    @Nested
    @DisplayName("Wither methods")
    class WitherMethods {

        @Test
        void when_withNameCalled_then_returnsNewPersonWithUpdatedName() {
            Person renamed = person.withName("Боб");

            assertNotSame(person, renamed);
            assertEquals("Алиса", person.getName());
            assertEquals("Боб", renamed.getName());
            assertEquals(person.getAddress(), renamed.getAddress());
        }

        @Test
        void when_withCityCalled_then_returnsNewPersonWithUpdatedCity() {
            Person moved = person.withCity("Казань");

            assertNotSame(person, moved);
            assertEquals("Москва", person.getAddress().getCity());
            assertEquals("Казань", moved.getAddress().getCity());
            assertEquals(person.getName(), moved.getName());
        }

        @Test
        void when_withStreetCalled_then_returnsNewPersonWithUpdatedStreet() {
            Person moved = person.withStreet("Арбат");

            assertNotSame(person, moved);
            assertEquals("Тверская", person.getAddress().getStreet());
            assertEquals("Арбат", moved.getAddress().getStreet());
        }

        @Test
        void when_withersChained_then_originalPersonRemainsIntact() {
            Person result = person
                    .withName("Боб")
                    .withCity("Казань")
                    .withStreet("Баумана");

            assertEquals("Алиса", person.getName());
            assertEquals("Москва", person.getAddress().getCity());
            assertEquals("Тверская", person.getAddress().getStreet());

            assertEquals("Боб", result.getName());
            assertEquals("Казань", result.getAddress().getCity());
            assertEquals("Баумана", result.getAddress().getStreet());
        }
    }

    @Nested
    @DisplayName("equals / hashCode")
    class EqualsHashCode {

        @Test
        void when_twoPersonsHaveSameValues_then_theyAreEqual() {
            Person other = new Person("Алиса", new Address("Москва", "Тверская"));

            assertEquals(person, other);
            assertEquals(person.hashCode(), other.hashCode());
        }

        @Test
        void when_personsHaveDifferentNames_then_notEqual() {
            Person other = new Person("Боб", new Address("Москва", "Тверская"));
            assertNotEquals(person, other);
        }

        @Test
        void when_personsHaveDifferentAddresses_then_notEqual() {
            Person other = new Person("Алиса", new Address("Питер", "Невский"));
            assertNotEquals(person, other);
        }

        @Test
        void when_comparedWithNullOrDifferentType_then_notEqual() {
            assertNotEquals(null, person);
            assertNotEquals("строка", person);
        }
    }

    @Nested
    @DisplayName("Validation")
    class Validation {

        @Test
        void when_nameIsNull_then_throwsNullPointerException() {
            assertThrows(NullPointerException.class,
                    () -> new Person(null, sourceAddress));
        }

        @Test
        void when_addressIsNull_then_throwsNullPointerException() {
            assertThrows(NullPointerException.class,
                    () -> new Person("Алиса", null));
        }

        @Test
        void when_withNameCalledWithNull_then_throwsAndOriginalUntouched() {
            assertThrows(NullPointerException.class, () -> person.withName(null));
            assertEquals("Алиса", person.getName());
        }
    }
}