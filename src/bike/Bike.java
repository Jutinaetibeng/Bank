package bike;

public class Bike {

    private boolean isOn;
    private int speed = 15;
    private int gear = 1;


    public void turnOn() {
        isOn = true;
    }

    public boolean getState() {
        return isOn;

    }

    public void turnOff() {
        isOn = false;
    }

    public void accelerate() {
        if (isOn) {
            if (gear == 1) {
                speed++;
            }
            if (speed > 20 && speed <= 30) {
                gear = 2;
            }
           else if (gear == 2) {
                speed = speed + 2;
            }

            if (speed > 30 && speed <= 40) {
                gear = 3;
            }
            if (gear == 3) {
                speed = speed + 3;
            }

            if (speed > 40) {
                gear = 4;
            }
            if (gear == 4) {
                speed = speed + 4;
            }
        }


    }

    public int getSpeed() {
        return speed;
    }


    public void decelerate() {
        if (isOn) {
            if (speed > 0) {
                if (gear == 1) {
                    speed--;
                }
                if (speed > 20 && speed <= 30) {
                    gear = 2;
                }
                if (gear == 2) {
                    speed = speed - 2;
                }

                if (speed > 30 && speed <= 40) {
                    gear = 3;
                }
                if (gear == 3) {
                    speed = speed - 3;
                }

                if (speed > 40) {
                    gear = 4;
                }
                if (gear == 4) {
                    speed = speed - 4;
                }
            }
        }
    }
}