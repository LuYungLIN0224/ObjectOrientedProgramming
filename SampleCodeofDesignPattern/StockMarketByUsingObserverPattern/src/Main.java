import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        products publisher = new products();

        Stock subscriber1 = new Stock();
        Stock subscriber2 = new Stock();
        Stock subscriber3 = new Stock();

        publisher.registerObserver(subscriber1);
        publisher.registerObserver(subscriber2);
        publisher.registerObserver(subscriber3);

        publisher.publish("Bruce",30.0,24.0);
        publisher.removeObserver(subscriber1);
        publisher.publish("iris",30.0,24.0);
        publisher.publish("lin",30.0,24.0);



    }}