
public class Main {
    public static void main(String[] args) {

        SUV creta = new SUV("Fortuner", false);
        creta.move(40,0);
        creta.accelerate(20);
        //creta.accelerate(-60);
        System.out.println("Currrent Gear :" + creta.getCurrentGear());
        System.out.println("Currrent Speed :" + creta.getcurrentSpeed());
    }
}