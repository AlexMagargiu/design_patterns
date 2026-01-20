package builder;

public class Main {
    public static void main(String[] args) {
        Car sportsCar = new CarBuilder()
            .setMotor("V8 Engine")
            .setWheels(4)
            .setColor("Red")
            .setHasSunroof(true)
            .build();

        Car familyCar = new CarBuilder()
            .setMotor("V6 Engine")
            .setWheels(4)
            .setColor("Blue")
            .setHasSunroof(false)
            .build();

        System.out.println("Sports Car: " + sportsCar);
        System.out.println("Family Car: " + familyCar);
    }
}