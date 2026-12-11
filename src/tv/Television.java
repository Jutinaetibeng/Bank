package tv;

public class Television {

    private int isOn = 0;
    private int volume;
    private int channelNumber;

    public void turnOn(){
        isOn = 1;
    }

    public int getState(){
        return isOn;
    }

    public void turnOff(){
        isOn = 0;
    }

    public void increaseVolume(){
        volume++;
    }

    public int getVolume(){
        return volume;
    }

    public void decreaseVolume(){
        volume--;
    }

    public void changeChannel(int channelNumber){
        if (channelNumber >=  1 ){
            this.channelNumber = channelNumber  ;

        }

    }

    public int getChannelNumber() {
        return this.channelNumber;
    }
}
