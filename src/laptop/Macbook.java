package laptop;

public class Macbook implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Macbook(){
        volume = 50;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Lenovo Laptop is powered on.");
    }

    @Override
    public void powerOff(){
        isPowerOn = false;
        System.out.println("Lenovo Laptop is powered off.");
    }

    @Override
    public void volumeUp(){
        if(isPowerOn){
            if(volume < MAX_VOL){
                volume += 10;
            }
            System.out.println("Volume: " + volume);
        }
    }

    @Override
    public void volumeDown() {
        if(isPowerOn){
            if(volume > MIN_VOL){
                volume -= 10;
            }
            System.out.println("Volume: " + volume);
        }
    }
}
