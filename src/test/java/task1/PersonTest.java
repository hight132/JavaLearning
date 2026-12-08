package task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Person (immutable) — task1")
class PersonTest {

    private Address sourceAddress;
    private Person person;

    @BeforeEach
    void setUp() {
        sourceAddress = new Address("Москва", "Тверская");
        person = new Person("Алиса", sourceAddress);
    }

    // Defensive copy
    @Nested
    @DisplayName("Defensive copy")
    class DefensiveCopy {

        @Test
        @DisplayName("Изменение исходного Address не влияет на Person")
        void changingSourceAddressDoesNotAffectPerson() {
            sourceAddress.setCity("Питер");
            sourceAddress.setStreet("Невский");

            assertEquals("Москва",   person.getAddress().getCity());
            assertEquals("Тверская", person.getAddress().getStreet());
        }

        @Test
        @DisplayName("Изменение Address из геттера не влияет на Person")
        void changingAddressFromGetterDoesNotAffectPerson() {
            Address returned = person.getAddress();
            returned.setCity("Сочи");

            assertEquals("Москва", person.getAddress().getCity());
        }

        @Test
        @DisplayName("getAddress() каждый раз возвращает новый объект")
        void getAddressReturnsFreshInstance() {
            Address a1 = person.getAddress();
            Address a2 = person.getAddress();

            assertNotSame(a1, a2);
            assertEquals(a1, a2);
        }

        @Test
        @DisplayName("Конструктор копирует, а не сохраняет ссылку")
        void constructorDoesCopy() {
            assertNotSame(sourceAddress, person.getAddress());
            assertEquals(sourceAddress, person.getAddress());
        }
    }

    // Wither-методы
    @Nested
    @DisplayName("Wither-методы")
    class WitherMethods {

        @Test
        @DisplayName("withName создаёт новый объект")
        void withNameReturnsNewObject() {
            Person renamed = person.withName("Боб");

            assertNotSame(person, renamed);
            assertEquals("Алиса", person.getName());
            assertEquals("Боб",   renamed.getName());
            assertEquals(person.getAddress(), renamed.getAddress());
        }

        @Test
        @DisplayName("withCity создаёт новый объект, исходный не меняется")
        void withCityReturnsNewObject() {
            Person moved = person.withCity("Казань");

            assertNotSame(person, moved);
            assertEquals("Москва", person.getAddress().getCity());
            assertEquals("Казань", moved.getAddress().getCity());
            assertEquals(person.getName(), moved.getName());
        }

        @Test
        @DisplayName("withStreet создаёт новый объект")
        void withStreetReturnsNewObject() {
            Person moved = person.withStreet("Арбат");

            assertNotSame(person, moved);
            assertEquals("Тверская", person.getAddress().getStreet());
            assertEquals("Арбат",    moved.getAddress().getStreet());
        }

        @Test
        @DisplayName("Цепочка wither-методов не ломает исходный объект")
        void chainOfWithersKeepsOriginalIntact() {
            Person result = person
                    .withName("Боб")
                    .withCity("Казань")
                    .withStreet("Баумана");

            assertEquals("Алиса",   person.getName());
            assertEquals("Москва",  person.getAddress().getCity());
            assertEquals("Тверская", person.getAddress().getStreet());

            assertEquals("Боб",     result.getName());
            assertEquals("Казань",  result.getAddress().getCity());
            assertEquals("Баумана", result.getAddress().getStreet());
        }
    }

    // equals / hashCode
    @Nested
    @DisplayName("equals / hashCode")
    class EqualsHashCode {

        @Test
        @DisplayName("Равные по значению объекты равны")
        void sameValuesAreEqual() {
            Person other = new Person("Алиса", new Address("Москва", "Тверская"));

            assertEquals(person, other);
            assertEquals(person.hashCode(), other.hashCode());
        }

        @Test
        @DisplayName("Разные имена — не равны")
        void differentNamesNotEqual() {
            Person other = new Person("Боб", new Address("Москва", "Тверская"));
            assertNotEquals(person, other);
        }

        @Test
        @DisplayName("Разные адреса — не равны")
        void differentAddressesNotEqual() {
            Person other = new Person("Алиса", new Address("Питер", "Невский"));
            assertNotEquals(person, other);
        }

        @Test
        @DisplayName("Сравнение с null и другим типом")
        void notEqualToNullOrOtherType() {
            assertNotEquals(null, person);
            assertNotEquals("строка", person);
        }
    }

    // Валидация
    @Nested
    @DisplayName("Валидация аргументов")
    class Validation {

        @Test
        @DisplayName("null в name → NPE")
        void nullNameThrows() {
            assertThrows(NullPointerException.class,
                    () -> new Person(null, sourceAddress));
        }

        @Test
        @DisplayName("null в address → NPE")
        void nullAddressThrows() {
            assertThrows(NullPointerException.class,
                    () -> new Person("Алиса", null));
        }

        @Test
        @DisplayName("withName(null) → NPE, объект не тронут")
        void withNullNameThrows() {
            assertThrows(NullPointerException.class, () -> person.withName(null));
            assertEquals("Алиса", person.getName());
        }
    }
}