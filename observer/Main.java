package observer;

public class Main {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        NewsSubscriber alice = new NewsSubscriber("Alice");
        NewsSubscriber bob = new NewsSubscriber("Bob");
        NewsSubscriber charlie = new NewsSubscriber("Charlie");

        agency.subscribe(alice);
        agency.subscribe(bob);
        agency.subscribe(charlie);

        agency.publishNews("Breaking: Java!");

        agency.unsubscribe(bob);

        agency.publishNews("Update: Design patterns!");
    }
}