import Adapter.LegacyRectangle;
import Adapter.RectangleAdapter;
import Adapter.Shape;
import Builder.Computer;
import ChainOfResponsibility.ErrorLogger;
import ChainOfResponsibility.FileLogger;
import ChainOfResponsibility.Logger;
import Decorator.Coffee;
import Decorator.MilkDecorator;
import Decorator.SimpleCoffee;
import Decorator.SugarDecorator;
import Proxy.Image;
import Proxy.ProxyImage;
import Strategy.CreditCardPayment;
import Strategy.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация всех паттернов ===\n");

        System.out.println("1. Стратегия:");
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678"));
        cart.checkout(150);

        System.out.println("\n2. Цепочка обязанностей:");
        Logger chain = new ErrorLogger(Logger.ERROR);
        chain.setNextLogger(new FileLogger(Logger.DEBUG));
        chain.logMessage(Logger.ERROR, "Test message");

        System.out.println("\n3. Строитель:");
        Computer computer = new Computer.ComputerBuilder("1TB", "16GB")
                .setBluetoothEnabled(true)
                .build();
        System.out.println(computer);

        System.out.println("\n4. Прокси:");
        Image image = new ProxyImage("photo.jpg");
        image.display();

        System.out.println("\n5. Декоратор:");
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " - $" + coffee.getCost());

        System.out.println("\n6. Адаптер:");
        LegacyRectangle legacyRect = new LegacyRectangle();
        Shape adaptedRect = new RectangleAdapter(legacyRect);
        adaptedRect.draw(0, 0, 100, 50);
    }
}