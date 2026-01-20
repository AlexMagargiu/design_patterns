package decorator;

public class Main {
    public static void main(String[] args) {
        Coffee basicCoffee = new BasicCoffee();
        System.out.println(basicCoffee.getDescription() + " = $" + basicCoffee.getPrice());

        Coffee coffeeWithMilk = new MilkDecorator(new BasicCoffee());
        System.out.println(coffeeWithMilk.getDescription() + " = $" + coffeeWithMilk.getPrice());

        Coffee coffeeWithMilkAndSugar = new SugarDecorator(new MilkDecorator(new BasicCoffee()));
        System.out.println(coffeeWithMilkAndSugar.getDescription() + " = $" + coffeeWithMilkAndSugar.getPrice());

        Coffee doubleSugarCoffee = new SugarDecorator(new SugarDecorator(new BasicCoffee()));
        System.out.println(doubleSugarCoffee.getDescription() + " = $" + doubleSugarCoffee.getPrice());
    }
}