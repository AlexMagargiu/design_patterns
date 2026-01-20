package decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.50;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }
}