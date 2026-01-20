package decorator;

public class BasicCoffee implements Coffee {
    @Override
    public double getPrice() {
        return 2.00;
    }

    @Override
    public String getDescription() {
        return "Basic Coffee";
    }
}