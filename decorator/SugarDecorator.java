package decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.25;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }
}