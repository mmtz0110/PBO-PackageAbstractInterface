package App;

import java.util.Scanner;
import laptop.*;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("""
        Pilih Laptop:
        1. Lenovo
        2. Toshiba
        3. Macbook
        """);
        System.out.print("Pilihan (1/2/3):");
        int pilih = input.nextInt();
        input.nextLine();

        Laptop laptop;

        switch (pilih){
            case 1:
                laptop = new Lenovo();
                break;
            case 2:
                laptop = new Toshiba();
                break;
            case 3:
                laptop = new Macbook();
                break;
            default:
                laptop = new Lenovo();
        }
        LaptopUser user = new LaptopUser(laptop);
        String menu;

        do{
            System.out.println("Pilih Menu:");
            System.out.println("ON");
            System.out.println("OFF");
            System.out.println("UP");
            System.out.println("DOWN");
            System.out.println("EXIT");
            System.out.print("Pilihan: ");
            menu = input.nextLine().toUpperCase();
            switch (menu){
                case "ON":
                    user.turnOnLaptop();
                    break;
                case "OFF":
                    user.turnOffLaptop();
                    break;
                case "UP":
                    user.makeLaptopLouder();
                    break;
                case "DOWN":
                    user.makeLaptopSilence();
                    break;
                case "EXIT":
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while(!menu.equals("EXIT"));
        input.close();
    }
}
