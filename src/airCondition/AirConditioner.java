package airCondition;

public class AirConditioner {
    private boolean isOn = false;
    private int temperature = 16;

    public void turnOn() {
        isOn = true;
    }

    public boolean getState(){
        return isOn;
    }

    public void turnOff() {
        isOn = false;
    }

    public void increase() {
        if (isOn){
            if (temperature < 30){
                temperature++;
            }

        }

    }
    public void Decrease(){
        if(isOn){
            if(temperature < 16){
                temperature--;
            }

        }
    }

    public int getTemperature(){
        return temperature;
    }

}