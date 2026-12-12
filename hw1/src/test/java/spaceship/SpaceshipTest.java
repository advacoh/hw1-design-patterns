package spaceship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Public tests for Q6. They all fail on the starter code. */
class SpaceshipTest {

    @Test
    void defaults() {
        Spaceship s = Spaceship.builder("Pebble").build();
        assertEquals("Pebble", s.name());
        assertEquals(Engine.ROCKET, s.engine());
        assertEquals(0, s.shields());
        assertFalse(s.hasDiscoBall());
        assertFalse(s.hasCatLitterBox());
        assertEquals(2, s.cupHolders());
    }

    @Test
    void fullyLoaded() {
        Spaceship s = Spaceship.builder("Cat-amaran")
                .engine(Engine.ION)
                .shields(3)
                .withCatLitterBox()
                .build();
        assertEquals(Engine.ION, s.engine());
        assertEquals(3, s.shields());
        assertTrue(s.hasCatLitterBox());
        assertFalse(s.hasDiscoBall());
    }

    @Test
    void warpNeedsShields() {
        Spaceship.Builder b = Spaceship.builder("Nebula Nugget").engine(Engine.WARP).shields(1);
        assertThrows(IllegalStateException.class, b::build);
    }
}
