package ru.aston.hometask.task3.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DecoratorTest {

    @Test
    void when_simpleCoffee_then_descriptionAndCost() {
        Coffee coffee = new SimpleCoffee();

        assertEquals("Coffee", coffee.description());
        assertEquals(100, coffee.cost());
    }

    @Test
    void when_coffeeDecoratedWithMilkAndSugar_then_descriptionAndCostUpdated() {
        Coffee coffee = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));

        assertEquals("Coffee + milk + sugar", coffee.description());
        assertEquals(140, coffee.cost());
    }
}