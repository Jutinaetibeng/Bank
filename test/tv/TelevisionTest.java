package tv;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TelevisionTest {

    @Test
    public void tvCanTurnOnTest(){
        Television tv = new Television();
        tv.turnOn();
        assertEquals(1, tv.getState());
    }

    @Test
    public void iTurnOnTv_tvCanTurnOffTest(){
        Television tv = new Television();
        tv.turnOn();
        assertEquals(1, tv.getState());
        tv.turnOff();
        assertEquals(0, tv.getState());
    }

    @Test
    public void iTurnOnTheTv_iCanDecreaseTheVolumTest() {
        Television tv = new Television();
        tv.turnOn();
        assertEquals(0, tv.getState());
        tv.increaseVolume();
        assertEquals(1, tv.getVolume());

    }


    @Test
    public void iTurnOnTheTv_iCanDecreaseTheVolumeTest(){
        Television tv = new Television();
        tv.turnOn();
        assertEquals(1, tv.getState());
        for(int count = 0; count < 12; count++) {
            tv.increaseVolume();
        }
        tv.decreaseVolume();
        assertEquals(11, tv.getVolume());
    }


    @Test
    public void changeChannelTest() {
        Television tv = new Television();

        tv.turnOn();
        assertEquals(1, tv.getState());

        tv.changeChannel(13);
        assertEquals(13, tv.getChannelNumber());
        tv.changeChannel(17);
        assertEquals(17, tv.getChannelNumber());
    }



}


