package builder;

public class Car {
    private String motor;
    private int wheels;
    private String color;
    private boolean hasSunroof;

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public void setWheels(int wheels) {
        this.wheels = wheels;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setHasSunroof(boolean hasSunroof) {
        this.hasSunroof = hasSunroof;
    }

    @Override
    public String toString() {
        return "Car [motor=" + motor + ", wheels=" + wheels + ", color=" + color + ", sunroof=" + hasSunroof + "]";
    }
}