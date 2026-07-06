package laptop;

public class LaptopUser {
    private Laptop laptop;

    public LaptopUser(Laptop laptop){
        this.laptop = laptop;
    }
    public void turnOnLaptop(){
        laptop.powerOn();
    }
    public void turnOffLaptop(){
        laptop.powerOff();
    }
    public void makeLaptopSilence(){
        laptop.volumeDown();
    }
    public void makeLaptopLouder(){
        laptop.volumeUp();
    }
}
