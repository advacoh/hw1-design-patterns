package bubbletea;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Public tests for Q5. They all fail on the starter code. */
class DrinkTest {

    @Test
    void plainMilkTea() {
        Drink d = new MilkTea();
        assertEquals("Milk tea", d.description());
        assertEquals(1800, d.price());
    }

    @Test
    void oneTopping() {
        Drink d = new Tapioca(new Matcha());
        assertEquals("Matcha + tapioca", d.description());
        assertEquals(2600, d.price());
    }

    @Test
    void toppingsStackInOrder() {
        Drink d = new CheeseFoam(new Tapioca(new MilkTea()));
        assertEquals("Milk tea + tapioca + cheese foam", d.description());
        assertEquals(2800, d.price());
    }

    @Test
    void doubleTapioca() {
        Drink d = new Tapioca(new Tapioca(new MilkTea()));
        assertEquals("Milk tea + tapioca + tapioca", d.description());
        assertEquals(2600, d.price());
    }
}
