package builder;

public class CarBuilder {
    private Car car;

    public CarBuilder() {
        this.car = new Car();
    }

    public CarBuilder setMotor(String motor) {
        car.setMotor(motor);
        return this;
    }

    public CarBuilder setWheels(int wheels) {
        car.setWheels(wheels);
        return this;
    }

    public CarBuilder setColor(String color) {
        car.setColor(color);
        return this;
    }

    public CarBuilder setHasSunroof(boolean hasSunroof) {
        car.setHasSunroof(hasSunroof);
        return this;
    }

    public Car build() {
        return car;
    }
}