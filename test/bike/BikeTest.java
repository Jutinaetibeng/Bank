package bike;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testBikeTurnsOn() {
        // Given
        Bike bike = new Bike();
        // whenp
        bike.turnOn();
        // check
        assertTrue(bike.getState());

    }


    @Test
    public void testBike() {

        // Given
        Bike bike = new Bike();
        // when
        bike.turnOn();
        bike.turnOff();
        // check
        assertFalse(bike.getState());
    }


    @Test
    public void testAccelerated() {
        // Given
        Bike bike = new Bike();
        //    when
        bike.turnOn();
        bike.accelerate();
        // check
        assertEquals(16, bike.getSpeed());

    }


    @Test
    public void testinCrement() {
        // Given
        Bike bike = new Bike();
        // when
        bike.turnOn();
        for (int count = 15; count <= 21; count++) {
            bike.accelerate();
        }
        // check
        assertEquals(26, bike.getSpeed());


    }

    @Test
    public void testcurrent() {
        // Given
        Bike bike = new Bike();

        bike.turnOn();
        for (int count = 1; count <= 26; count++) {
            bike.accelerate();
        }
        assertEquals(37, bike.getSpeed());
    }

    @Test
    public void testGearFour(){
        // Geven
        Bike bike = new Bike();
        // When
        bike.turnOn();
        for (int count = 0; count <= 30; count++){
            bike.accelerate();

        }
        // check
        assertEquals(59,bike.getSpeed());
    }


    @Test
    public void testDeccelerated(){
        // Given
        Bike bike = new Bike();
        //when
        bike.turnOn();
        for (int count = 1; count <= 7; count++) {
            bike.accelerate();
        }
        bike.decelerate();
        // Check
        assertEquals(6, bike.getSpeed());
    }

    @Test
    public void testBikedeccelerated(){
        // Given
        Bike bike = new Bike();
        // When
        bike.turnOn();
        for (int count = 1; count <= 22; count++){
            bike.accelerate();
        }
        bike.decelerate();
        // Check
        assertEquals(23, bike.getSpeed());
    }

    @Test
    public void  testBikedecceleratedingearthree(){
        // Given
        Bike bike = new Bike();
        // when
        bike.turnOn();
        for(int count = 1; count <= 26; count++){
            bike.accelerate();
        }
        bike.decelerate();
        // Check
        assertEquals(34,bike.getSpeed());


    }

    @Test
    public void  testBikeCannotDecelerateLowerThanZero() {
        // Given
        Bike bike = new Bike();
        // when
        bike.turnOn();
        bike.decelerate();
        // Check
        assertEquals(16, bike.getSpeed());
    }




    }





