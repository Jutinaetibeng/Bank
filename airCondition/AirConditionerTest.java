package airCondition;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {
    @Test
    public void testIsOn(){
        AirConditioner myAC = new AirConditioner();
        myAC.turnOn();
        assertTrue(myAC.getState());

    }

    @Test
    public  void testIsOff(){
        AirConditioner myAC = new AirConditioner();
        myAC.turnOn();
        myAC.turnOff();
        assertFalse(myAC.getState());

    }
    @Test
    public void testTemperature(){
        AirConditioner myAC = new AirConditioner();
        myAC.turnOn();
        myAC.increase();
        assertEquals(17,myAC.getTemperature());


    }
    @Test
    public void testDecrease(){
        AirConditioner myAC = new AirConditioner();
        myAC.turnOn();
        myAC.Decrease();
        assertEquals(16 ,myAC.getTemperature());
    }

    @Test
    public void testIncrease(){
        AirConditioner myAC = new AirConditioner();
        myAC.turnOn();
        myAC.increase();
        assertEquals(17,myAC.getTemperature());
    }

}